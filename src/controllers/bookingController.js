const { query } = require('../config/db');

const bookingWithDetails = `
  SELECT b.*,
    json_build_object(
      'id',k.id,'title',k.title,'address',k.address,'city',k.city,
      'price',k.price,'price_period',k.price_period,'type',k.type,
      'photos',k.photos,'rating',k.rating,'review_count',k.review_count,
      'is_available',k.is_available,'is_featured',k.is_featured,
      'lat',k.lat,'lng',k.lng,'size',k.size,'facilities',k.facilities,
      'description',k.description,'video_url',k.video_url,'distance',null,
      'owner',null,'created_at',k.created_at,'updated_at',k.updated_at
    ) AS kost,
    json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,
      'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS user
  FROM bookings b
  JOIN kost k ON k.id = b.kost_id
  JOIN users u ON u.id = b.user_id
`;

// POST /bookings
exports.createBooking = async (req, res) => {
  try {
    const { kost_id, schedule_date, schedule_time, notes } = req.body;

    const { rows: [kost] } = await query('SELECT id FROM kost WHERE id=$1', [kost_id]);
    if (!kost) return res.status(404).json({ success: false, message: 'Kost tidak ditemukan' });

    const { rows: [booking] } = await query(`
      INSERT INTO bookings (kost_id, user_id, schedule_date, schedule_time, notes)
      VALUES ($1,$2,$3,$4,$5) RETURNING id
    `, [kost_id, req.user.id, schedule_date, schedule_time, notes || '']);

    const { rows: [result] } = await query(`${bookingWithDetails} WHERE b.id=$1`, [booking.id]);
    res.status(201).json({ success: true, message: 'Booking survei berhasil dibuat', data: result });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /bookings
exports.getMyBookings = async (req, res) => {
  try {
    const { rows } = await query(`${bookingWithDetails} WHERE b.user_id=$1 ORDER BY b.created_at DESC`, [req.user.id]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// DELETE /bookings/:id
exports.cancelBooking = async (req, res) => {
  try {
    const { rows } = await query('SELECT * FROM bookings WHERE id=$1 AND user_id=$2', [req.params.id, req.user.id]);
    if (!rows.length) return res.status(404).json({ success: false, message: 'Booking tidak ditemukan' });
    if (rows[0].status !== 'pending') return res.status(400).json({ success: false, message: 'Hanya booking pending yang bisa dibatalkan' });

    await query('UPDATE bookings SET status=$1 WHERE id=$2', ['cancelled', req.params.id]);
    res.json({ success: true, message: 'Booking dibatalkan', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
