const { query } = require('../config/db');

// POST /reviews
exports.submitReview = async (req, res) => {
  try {
    const { kost_id, rating, comment } = req.body;

    const { rows: [kost] } = await query('SELECT id FROM kost WHERE id=$1', [kost_id]);
    if (!kost) return res.status(404).json({ success: false, message: 'Kost tidak ditemukan' });

    const { rows: [review] } = await query(`
      INSERT INTO reviews (kost_id, user_id, rating, comment)
      VALUES ($1,$2,$3,$4)
      ON CONFLICT (kost_id, user_id)
      DO UPDATE SET rating=$3, comment=$4
      RETURNING *
    `, [kost_id, req.user.id, rating, comment]);

    const u = req.user;
    res.status(201).json({
      success: true, message: 'Ulasan berhasil dikirim',
      data: {
        ...review,
        user: { id: u.id, name: u.name, email: u.email, phone: u.phone,
          role: u.role, avatar: u.avatar, is_verified: u.is_verified, created_at: u.created_at }
      }
    });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
