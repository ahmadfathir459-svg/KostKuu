const jwt = require('jsonwebtoken');
const { query } = require('../config/db');

module.exports = (io) => {
  // Auth middleware for socket
  io.use(async (socket, next) => {
    try {
      const token = socket.handshake.auth.token || socket.handshake.headers.authorization?.split(' ')[1];
      if (!token) return next(new Error('Authentication error'));

      const decoded = jwt.verify(token, process.env.JWT_SECRET);
      const { rows } = await query('SELECT id, name, avatar FROM users WHERE id=$1', [decoded.userId]);
      if (!rows.length) return next(new Error('User not found'));

      socket.user = rows[0];
      next();
    } catch (err) {
      next(new Error('Authentication error'));
    }
  });

  io.on('connection', async (socket) => {
    const userId = socket.user.id;
    console.log(`🔌 User connected: ${socket.user.name} (${userId})`);

    // Mark user online
    await query('UPDATE users SET is_online=true, last_seen=NOW() WHERE id=$1', [userId]);
    socket.join(`user:${userId}`);

    // Notify contacts that user is online
    socket.broadcast.emit('user_online', { user_id: userId });

    // ── JOIN ROOM ──────────────────────────────────────────
    socket.on('join_room', async (roomId) => {
      try {
        const { rows } = await query(
          'SELECT * FROM chat_rooms WHERE id=$1 AND (user1_id=$2 OR user2_id=$2)',
          [roomId, userId]
        );
        if (!rows.length) {
          socket.emit('error', { message: 'Akses ditolak ke room ini' });
          return;
        }
        socket.join(`room:${roomId}`);
        console.log(`📬 ${socket.user.name} joined room ${roomId}`);

        // Mark messages as read
        await query(
          'UPDATE chat_messages SET is_read=true WHERE room_id=$1 AND sender_id!=$2',
          [roomId, userId]
        );
        io.to(`room:${roomId}`).emit('messages_read', { room_id: roomId, user_id: userId });
      } catch (err) {
        console.error('join_room error:', err.message);
      }
    });

    // ── LEAVE ROOM ─────────────────────────────────────────
    socket.on('leave_room', (roomId) => {
      socket.leave(`room:${roomId}`);
    });

    // ── SEND MESSAGE ───────────────────────────────────────
    socket.on('send_message', async ({ room_id, content, type = 'text' }) => {
      try {
        const { rows: room } = await query(
          'SELECT * FROM chat_rooms WHERE id=$1 AND (user1_id=$2 OR user2_id=$2)',
          [room_id, userId]
        );
        if (!room.length) return;

        const { rows: [msg] } = await query(
          'INSERT INTO chat_messages (room_id, sender_id, content, type) VALUES ($1,$2,$3,$4) RETURNING *',
          [room_id, userId, content, type]
        );
        await query('UPDATE chat_rooms SET last_message_id=$1, updated_at=NOW() WHERE id=$2', [msg.id, room_id]);

        const result = { ...msg, sender: socket.user };

        // Broadcast to room
        io.to(`room:${room_id}`).emit('new_message', result);

        // Notify the other user even if not in room
        const otherUserId = room[0].user1_id === userId ? room[0].user2_id : room[0].user1_id;
        io.to(`user:${otherUserId}`).emit('notification_message', {
          room_id, sender: socket.user, content, type, created_at: msg.created_at
        });
      } catch (err) {
        console.error('send_message error:', err.message);
        socket.emit('error', { message: 'Gagal mengirim pesan' });
      }
    });

    // ── TYPING INDICATOR ──────────────────────────────────
    socket.on('typing', ({ room_id }) => {
      socket.to(`room:${room_id}`).emit('user_typing', { user_id: userId, room_id });
    });

    socket.on('stop_typing', ({ room_id }) => {
      socket.to(`room:${room_id}`).emit('user_stop_typing', { user_id: userId, room_id });
    });

    // ── DISCONNECT ─────────────────────────────────────────
    socket.on('disconnect', async () => {
      await query('UPDATE users SET is_online=false, last_seen=NOW() WHERE id=$1', [userId]);
      socket.broadcast.emit('user_offline', { user_id: userId, last_seen: new Date() });
      console.log(`❌ User disconnected: ${socket.user.name}`);
    });
  });
};
