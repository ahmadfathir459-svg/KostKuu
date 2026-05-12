const { query } = require('../config/db');

// GET /notifications
exports.getNotifications = async (req, res) => {
  try {
    const { page = 1 } = req.query;
    const limit = 20;
    const offset = (parseInt(page) - 1) * limit;

    const { rows: [{ count }] } = await query(
      'SELECT COUNT(*) FROM notifications WHERE user_id=$1', [req.user.id]
    );
    const { rows } = await query(
      'SELECT * FROM notifications WHERE user_id=$1 ORDER BY created_at DESC LIMIT $2 OFFSET $3',
      [req.user.id, limit, offset]
    );

    res.json({
      success: true,
      data: rows,
      total: parseInt(count),
      page: parseInt(page),
      total_pages: Math.ceil(parseInt(count) / limit)
    });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /notifications/:id/read
exports.markRead = async (req, res) => {
  try {
    await query('UPDATE notifications SET is_read=true WHERE id=$1 AND user_id=$2', [req.params.id, req.user.id]);
    res.json({ success: true, message: 'Notifikasi ditandai dibaca', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /notifications/read-all
exports.markAllRead = async (req, res) => {
  try {
    await query('UPDATE notifications SET is_read=true WHERE user_id=$1', [req.user.id]);
    res.json({ success: true, message: 'Semua notifikasi ditandai dibaca', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// Helper: create notification (internal use)
exports.createNotification = async (userId, title, body, type, data = {}) => {
  try {
    await query(
      'INSERT INTO notifications (user_id, title, body, type, data) VALUES ($1,$2,$3,$4,$5)',
      [userId, title, body, type, JSON.stringify(data)]
    );
  } catch (err) {
    console.error('Failed to create notification:', err.message);
  }
};
