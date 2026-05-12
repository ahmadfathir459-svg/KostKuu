const { query } = require('../config/db');

const participantOf = (userId) => `
  SELECT r.*,
    CASE WHEN r.user1_id=$1 THEN r.user2_id ELSE r.user1_id END AS participant_id
  FROM chat_rooms r
  WHERE r.user1_id=$1 OR r.user2_id=$1
`;

// GET /chat/rooms
exports.getChatRooms = async (req, res) => {
  try {
    const { rows } = await query(`
      SELECT
        r.id, r.kost_id, r.updated_at, r.created_at,
        json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
          'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS participant,
        json_build_object('id',m.id,'room_id',m.room_id,'content',m.content,'type',m.type,
          'is_read',m.is_read,'created_at',m.created_at,'sender',
          json_build_object('id',ms.id,'name',ms.name,'avatar',ms.avatar,'role',ms.role,
            'email',ms.email,'phone',ms.phone,'is_verified',ms.is_verified,'created_at',ms.created_at)
        ) AS last_message,
        COALESCE(k.title, NULL) AS kost_title,
        (SELECT COUNT(*) FROM chat_messages cm WHERE cm.room_id=r.id AND cm.is_read=false AND cm.sender_id != $1) AS unread_count
      FROM chat_rooms r
      JOIN users u ON u.id = CASE WHEN r.user1_id=$1 THEN r.user2_id ELSE r.user1_id END
      LEFT JOIN chat_messages m ON m.id = r.last_message_id
      LEFT JOIN users ms ON ms.id = m.sender_id
      LEFT JOIN kost k ON k.id = r.kost_id
      WHERE r.user1_id=$1 OR r.user2_id=$1
      ORDER BY r.updated_at DESC
    `, [req.user.id]);

    // Build full kost object for each room
    const roomsWithKost = await Promise.all(rows.map(async (room) => {
      let kost = null;
      if (room.kost_id) {
        const { rows: [k] } = await query(
          `SELECT id,title,address,city,price,price_period,type,photos,rating,review_count,
                  is_available,is_featured,lat,lng,size,facilities,description,video_url,created_at,updated_at
           FROM kost WHERE id=$1`, [room.kost_id]
        );
        kost = k ? { ...k, distance: null, owner: null } : null;
      }
      return { ...room, kost };
    }));

    res.json({ success: true, message: 'OK', data: roomsWithKost });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /chat/rooms/:roomId/messages
exports.getMessages = async (req, res) => {
  try {
    const { roomId } = req.params;
    const { page = 1 } = req.query;
    const limit = 30;
    const offset = (parseInt(page) - 1) * limit;

    // Check access
    const { rows: room } = await query(
      'SELECT * FROM chat_rooms WHERE id=$1 AND (user1_id=$2 OR user2_id=$2)', [roomId, req.user.id]
    );
    if (!room.length) return res.status(403).json({ success: false, message: 'Akses ditolak' });

    const { rows: [{ count }] } = await query('SELECT COUNT(*) FROM chat_messages WHERE room_id=$1', [roomId]);
    const { rows } = await query(`
      SELECT m.*,
        json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
          'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS sender
      FROM chat_messages m JOIN users u ON u.id=m.sender_id
      WHERE m.room_id=$1
      ORDER BY m.created_at DESC
      LIMIT $2 OFFSET $3
    `, [roomId, limit, offset]);

    res.json({
      success: true,
      data: rows.reverse(),
      total: parseInt(count),
      page: parseInt(page),
      total_pages: Math.ceil(parseInt(count) / limit)
    });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /chat/messages
exports.sendMessage = async (req, res) => {
  try {
    const { room_id, content, type = 'text' } = req.body;

    // Check access
    const { rows: room } = await query(
      'SELECT * FROM chat_rooms WHERE id=$1 AND (user1_id=$2 OR user2_id=$2)', [room_id, req.user.id]
    );
    if (!room.length) return res.status(403).json({ success: false, message: 'Akses ditolak' });

    const { rows: [msg] } = await query(`
      INSERT INTO chat_messages (room_id, sender_id, content, type) VALUES ($1,$2,$3,$4) RETURNING *
    `, [room_id, req.user.id, content, type]);

    await query('UPDATE chat_rooms SET last_message_id=$1, updated_at=NOW() WHERE id=$2', [msg.id, room_id]);

    const { rows: [sender] } = await query('SELECT * FROM users WHERE id=$1', [req.user.id]);

    const result = {
      ...msg,
      sender: { id: sender.id, name: sender.name, email: sender.email, phone: sender.phone,
        role: sender.role, avatar: sender.avatar, is_verified: sender.is_verified, created_at: sender.created_at }
    };

    // Emit via socket if available
    if (req.app.get('io')) {
      req.app.get('io').to(`room:${room_id}`).emit('new_message', result);
    }

    res.status(201).json({ success: true, message: 'Pesan terkirim', data: result });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /chat/rooms/:roomId/read
exports.markAsRead = async (req, res) => {
  try {
    const { roomId } = req.params;
    await query(
      'UPDATE chat_messages SET is_read=true WHERE room_id=$1 AND sender_id!=$2',
      [roomId, req.user.id]
    );
    res.json({ success: true, message: 'Pesan ditandai sudah dibaca', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /chat/rooms
exports.startChat = async (req, res) => {
  try {
    const { participant_id, kost_id } = req.body;
    const userId = req.user.id;

    // Check if room already exists
    const { rows: existing } = await query(`
      SELECT * FROM chat_rooms
      WHERE ((user1_id=$1 AND user2_id=$2) OR (user1_id=$2 AND user2_id=$1))
      AND (kost_id=$3 OR ($3::uuid IS NULL AND kost_id IS NULL))
    `, [userId, participant_id, kost_id || null]);

    if (existing.length) {
      const room = existing[0];
      const { rows: [participant] } = await query('SELECT * FROM users WHERE id=$1', [participant_id]);
      return res.json({ success: true, message: 'Room sudah ada', data: { ...room, participant, last_message: null, unread_count: 0, kost: null } });
    }

    const { rows: [room] } = await query(`
      INSERT INTO chat_rooms (user1_id, user2_id, kost_id) VALUES ($1,$2,$3) RETURNING *
    `, [userId, participant_id, kost_id || null]);

    const { rows: [participant] } = await query('SELECT * FROM users WHERE id=$1', [participant_id]);
    res.status(201).json({ success: true, message: 'Chat dimulai', data: { ...room, participant, last_message: null, unread_count: 0, kost: null } });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
