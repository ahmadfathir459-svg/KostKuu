const { query } = require('../config/db');
const path = require('path');

// ── DASHBOARD ──────────────────────────────────────────────

// GET /pemilik/dashboard
exports.getDashboard = async (req, res) => {
  try {
    const ownerId = req.user.id;

    const { rows: [stats] } = await query(`
      SELECT
        COUNT(k.id) FILTER (WHERE true) AS total_kamar,
        COUNT(k.id) FILTER (WHERE k.is_available = false) AS kamar_terisi,
        COUNT(k.id) FILTER (WHERE k.is_available = true) AS kamar_kosong
      FROM kost k WHERE k.owner_id = $1
    `, [ownerId]);

    const { rows: [penyewaStats] } = await query(`
      SELECT COUNT(*) AS total_penyewa
      FROM penyewa p JOIN kost k ON k.id=p.kost_id
      WHERE k.owner_id=$1 AND p.status='active'
    `, [ownerId]);

    const { rows: [pendapatan] } = await query(`
      SELECT COALESCE(SUM(t.amount),0) AS pendapatan_bulan_ini
      FROM tagihan t
      JOIN penyewa p ON p.id=t.penyewa_id
      JOIN kost k ON k.id=p.kost_id
      WHERE k.owner_id=$1 AND t.status='paid'
        AND EXTRACT(MONTH FROM COALESCE(t.paid_date,NOW()))=EXTRACT(MONTH FROM NOW())
        AND EXTRACT(YEAR FROM COALESCE(t.paid_date,NOW()))=EXTRACT(YEAR FROM NOW())
    `, [ownerId]);

    const { rows: [tagihan] } = await query(`
      SELECT COUNT(*) AS pending_tagihan
      FROM tagihan t
      JOIN penyewa p ON p.id=t.penyewa_id
      JOIN kost k ON k.id=p.kost_id
      WHERE k.owner_id=$1 AND t.status IN ('unpaid','overdue')
    `, [ownerId]);

    const { rows: [pesan] } = await query(`
      SELECT COUNT(*) AS pesan_belum_dibaca
      FROM chat_messages m
      JOIN chat_rooms r ON r.id=m.room_id
      WHERE (r.user1_id=$1 OR r.user2_id=$1) AND m.sender_id!=$1 AND m.is_read=false
    `, [ownerId]);

    const { rows: [survei] } = await query(`
      SELECT COUNT(*) AS survei_hari_ini
      FROM bookings b JOIN kost k ON k.id=b.kost_id
      WHERE k.owner_id=$1 AND DATE(b.schedule_date)=CURRENT_DATE AND b.status='pending'
    `, [ownerId]);

    const totalKamar = parseInt(stats.total_kamar) || 0;
    const kamarTerisi = parseInt(stats.kamar_terisi) || 0;

    res.json({
      success: true, message: 'OK',
      data: {
        total_kamar: totalKamar,
        kamar_terisi: kamarTerisi,
        kamar_kosong: parseInt(stats.kamar_kosong) || 0,
        total_penyewa: parseInt(penyewaStats.total_penyewa) || 0,
        pendapatan_bulan_ini: parseInt(pendapatan.pendapatan_bulan_ini) || 0,
        pending_tagihan: parseInt(tagihan.pending_tagihan) || 0,
        pesan_belum_dibaca: parseInt(pesan.pesan_belum_dibaca) || 0,
        survei_hari_ini: parseInt(survei.survei_hari_ini) || 0,
        occupancy_rate: totalKamar > 0 ? parseFloat((kamarTerisi / totalKamar * 100).toFixed(1)) : 0
      }
    });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /pemilik/pendapatan
exports.getPendapatan = async (req, res) => {
  try {
    const { year = new Date().getFullYear() } = req.query;
    const { rows } = await query(`
      SELECT t.month, SUM(t.amount) AS amount
      FROM tagihan t
      JOIN penyewa p ON p.id=t.penyewa_id
      JOIN kost k ON k.id=p.kost_id
      WHERE k.owner_id=$1 AND t.year=$2 AND t.status='paid'
      GROUP BY t.month
      ORDER BY MIN(t.paid_date)
    `, [req.user.id, year]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// ── KAMAR ──────────────────────────────────────────────────

// GET /pemilik/kamar
exports.getMyKamar = async (req, res) => {
  try {
    const { rows } = await query(
      'SELECT *, null::float AS distance, null AS owner FROM kost WHERE owner_id=$1 ORDER BY created_at DESC',
      [req.user.id]
    );
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /pemilik/kamar
exports.addKamar = async (req, res) => {
  try {
    const { title, description, address, city, lat, lng, price, price_period,
            type, size, facilities, is_featured } = req.body;

    const { rows: [kost] } = await query(`
      INSERT INTO kost (owner_id, title, description, address, city, lat, lng, price, price_period, type, size, facilities, is_featured)
      VALUES ($1,$2,$3,$4,$5,$6,$7,$8,$9,$10,$11,$12,$13)
      RETURNING *, null::float AS distance, null AS owner
    `, [req.user.id, title, description, address, city, lat, lng, price,
        price_period || 'month', type, size, facilities || [], is_featured || false]);

    res.status(201).json({ success: true, message: 'Kamar berhasil ditambahkan', data: kost });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /pemilik/kamar/:id
exports.updateKamar = async (req, res) => {
  try {
    const { rows: existing } = await query('SELECT * FROM kost WHERE id=$1 AND owner_id=$2', [req.params.id, req.user.id]);
    if (!existing.length) return res.status(404).json({ success: false, message: 'Kamar tidak ditemukan' });

    const fields = ['title','description','address','city','lat','lng','price','price_period','type','size','facilities','is_featured','is_available'];
    const updates = [];
    const values = [];
    let idx = 1;

    for (const f of fields) {
      if (req.body[f] !== undefined) {
        updates.push(`${f}=$${idx++}`);
        values.push(req.body[f]);
      }
    }
    if (!updates.length) return res.status(400).json({ success: false, message: 'Tidak ada data yang diubah' });

    values.push(req.params.id);
    const { rows: [kost] } = await query(
      `UPDATE kost SET ${updates.join(',')}, updated_at=NOW() WHERE id=$${idx} RETURNING *, null::float AS distance, null AS owner`,
      values
    );
    res.json({ success: true, message: 'Kamar diperbarui', data: kost });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// DELETE /pemilik/kamar/:id
exports.deleteKamar = async (req, res) => {
  try {
    const { rows } = await query('DELETE FROM kost WHERE id=$1 AND owner_id=$2 RETURNING id', [req.params.id, req.user.id]);
    if (!rows.length) return res.status(404).json({ success: false, message: 'Kamar tidak ditemukan' });
    res.json({ success: true, message: 'Kamar dihapus', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /pemilik/kamar/:id/status
exports.toggleKamarStatus = async (req, res) => {
  try {
    const { is_available } = req.body;
    const { rows } = await query(
      'UPDATE kost SET is_available=$1, updated_at=NOW() WHERE id=$2 AND owner_id=$3 RETURNING id',
      [is_available, req.params.id, req.user.id]
    );
    if (!rows.length) return res.status(404).json({ success: false, message: 'Kamar tidak ditemukan' });
    res.json({ success: true, message: 'Status kamar diperbarui', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /pemilik/kamar/:id/photos (multipart)
exports.uploadPhoto = async (req, res) => {
  try {
    if (!req.file) return res.status(400).json({ success: false, message: 'File tidak ditemukan' });

    const photoUrl = `/uploads/${req.file.filename}`;
    await query('UPDATE kost SET photos = array_append(photos,$1), updated_at=NOW() WHERE id=$2 AND owner_id=$3', [photoUrl, req.params.id, req.user.id]);
    res.json({ success: true, message: 'Foto berhasil diupload', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /pemilik/kamar/:id/video (multipart)
exports.uploadVideo = async (req, res) => {
  try {
    if (!req.file) return res.status(400).json({ success: false, message: 'File tidak ditemukan' });

    const videoUrl = `/uploads/${req.file.filename}`;
    await query('UPDATE kost SET video_url=$1, updated_at=NOW() WHERE id=$2 AND owner_id=$3', [videoUrl, req.params.id, req.user.id]);
    res.json({ success: true, message: 'Video berhasil diupload', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// ── PENYEWA ────────────────────────────────────────────────

const penyewaWithUser = `
  SELECT p.*,
    json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
      'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS user
  FROM penyewa p
  JOIN kost k ON k.id=p.kost_id
  LEFT JOIN users u ON u.id=p.user_id
  WHERE k.owner_id=$1
`;

// GET /pemilik/penyewa
exports.getMyPenyewa = async (req, res) => {
  try {
    const { rows } = await query(`${penyewaWithUser} ORDER BY p.created_at DESC`, [req.user.id]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /pemilik/penyewa
exports.addPenyewa = async (req, res) => {
  try {
    const { user_id, kost_id, room_number, start_date, end_date } = req.body;

    // Verify kost belongs to owner
    const { rows: kost } = await query('SELECT id FROM kost WHERE id=$1 AND owner_id=$2', [kost_id, req.user.id]);
    if (!kost.length) return res.status(404).json({ success: false, message: 'Kamar tidak ditemukan' });

    const { rows: [p] } = await query(`
      INSERT INTO penyewa (user_id, kost_id, room_number, start_date, end_date)
      VALUES ($1,$2,$3,$4,$5) RETURNING *
    `, [user_id, kost_id, room_number, start_date, end_date]);

    const { rows: [result] } = await query(`${penyewaWithUser} AND p.id=$2`, [req.user.id, p.id]);
    res.status(201).json({ success: true, message: 'Penyewa berhasil ditambahkan', data: result });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /pemilik/penyewa/:id
exports.updatePenyewa = async (req, res) => {
  try {
    const fields = ['room_number','start_date','end_date','status','ktp_url'];
    const updates = [], values = [];
    let idx = 1;
    for (const f of fields) {
      if (req.body[f] !== undefined) { updates.push(`${f}=$${idx++}`); values.push(req.body[f]); }
    }
    values.push(req.params.id);
    await query(`UPDATE penyewa SET ${updates.join(',')}, updated_at=NOW() WHERE id=$${idx}`, values);

    const { rows: [result] } = await query(`${penyewaWithUser} AND p.id=$2`, [req.user.id, req.params.id]);
    if (!result) return res.status(404).json({ success: false, message: 'Penyewa tidak ditemukan' });
    res.json({ success: true, message: 'Data penyewa diperbarui', data: result });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// DELETE /pemilik/penyewa/:id
exports.deletePenyewa = async (req, res) => {
  try {
    await query(`
      DELETE FROM penyewa p USING kost k
      WHERE p.kost_id=k.id AND k.owner_id=$1 AND p.id=$2
    `, [req.user.id, req.params.id]);
    res.json({ success: true, message: 'Penyewa dihapus', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// ── TAGIHAN ────────────────────────────────────────────────

const tagihanWithPenyewa = `
  SELECT t.*,
    json_build_object(
      'id',p.id,'kost_id',p.kost_id,'room_number',p.room_number,
      'start_date',p.start_date,'end_date',p.end_date,'status',p.status,'ktp_url',p.ktp_url,
      'user', json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
        'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at)
    ) AS penyewa
  FROM tagihan t
  JOIN penyewa p ON p.id=t.penyewa_id
  JOIN kost k ON k.id=p.kost_id
  LEFT JOIN users u ON u.id=p.user_id
  WHERE k.owner_id=$1
`;

// GET /pemilik/tagihan
exports.getTagihan = async (req, res) => {
  try {
    const { status = 'all' } = req.query;
    let sql = tagihanWithPenyewa;
    const params = [req.user.id];
    if (status !== 'all') { sql += ` AND t.status=$2`; params.push(status); }
    sql += ' ORDER BY t.created_at DESC';

    const { rows } = await query(sql, params);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /pemilik/tagihan/:id/lunas
exports.tandaiLunas = async (req, res) => {
  try {
    await query(`
      UPDATE tagihan t SET status='paid', paid_date=CURRENT_DATE, updated_at=NOW()
      FROM penyewa p JOIN kost k ON k.id=p.kost_id
      WHERE t.penyewa_id=p.id AND k.owner_id=$1 AND t.id=$2
    `, [req.user.id, req.params.id]);
    res.json({ success: true, message: 'Tagihan ditandai lunas', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /pemilik/tagihan/:id/kirim
exports.kirimTagihan = async (req, res) => {
  try {
    // Placeholder: in production, send WhatsApp/email notification
    console.log(`📨 Sending tagihan notification for id: ${req.params.id}`);
    res.json({ success: true, message: 'Tagihan berhasil dikirim ke penyewa', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// ── ULASAN ─────────────────────────────────────────────────

// GET /pemilik/ulasan
exports.getMyUlasan = async (req, res) => {
  try {
    const { rows } = await query(`
      SELECT r.*,
        json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
          'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS user
      FROM reviews r
      JOIN kost k ON k.id=r.kost_id
      JOIN users u ON u.id=r.user_id
      WHERE k.owner_id=$1
      ORDER BY r.created_at DESC
    `, [req.user.id]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /pemilik/ulasan/:id/reply
exports.replyUlasan = async (req, res) => {
  try {
    const { reply } = req.body;
    await query(`
      UPDATE reviews r SET reply=$1
      FROM kost k WHERE r.kost_id=k.id AND k.owner_id=$2 AND r.id=$3
    `, [reply, req.user.id, req.params.id]);
    res.json({ success: true, message: 'Balasan berhasil dikirim', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// ── BOOKINGS (PEMILIK) ─────────────────────────────────────

const pemilikBookingQ = `
  SELECT b.*,
    json_build_object('id',k.id,'title',k.title,'address',k.address,'city',k.city,
      'price',k.price,'price_period',k.price_period,'type',k.type,'photos',k.photos,
      'rating',k.rating,'review_count',k.review_count,'is_available',k.is_available,
      'is_featured',k.is_featured,'lat',k.lat,'lng',k.lng,'size',k.size,
      'facilities',k.facilities,'description',k.description,'video_url',k.video_url,
      'distance',null,'owner',null,'created_at',k.created_at,'updated_at',k.updated_at) AS kost,
    json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
      'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS user
  FROM bookings b
  JOIN kost k ON k.id=b.kost_id
  JOIN users u ON u.id=b.user_id
  WHERE k.owner_id=$1
`;

// GET /pemilik/bookings
exports.getPemilikBookings = async (req, res) => {
  try {
    const { rows } = await query(`${pemilikBookingQ} ORDER BY b.created_at DESC`, [req.user.id]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /pemilik/bookings/:id/confirm
exports.confirmBooking = async (req, res) => {
  try {
    await query(`
      UPDATE bookings b SET status='confirmed', updated_at=NOW()
      FROM kost k WHERE b.kost_id=k.id AND k.owner_id=$1 AND b.id=$2
    `, [req.user.id, req.params.id]);
    res.json({ success: true, message: 'Booking dikonfirmasi', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /pemilik/bookings/:id/cancel
exports.cancelBooking = async (req, res) => {
  try {
    await query(`
      UPDATE bookings b SET status='cancelled', updated_at=NOW()
      FROM kost k WHERE b.kost_id=k.id AND k.owner_id=$1 AND b.id=$2
    `, [req.user.id, req.params.id]);
    res.json({ success: true, message: 'Booking dibatalkan', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
