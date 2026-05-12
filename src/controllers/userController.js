const bcrypt = require('bcryptjs');
const path = require('path');
const { query } = require('../config/db');

const formatUser = (u) => ({
  id: u.id, name: u.name, email: u.email, phone: u.phone,
  role: u.role, avatar: u.avatar, is_verified: u.is_verified, created_at: u.created_at
});

// GET /user/profile
exports.getProfile = async (req, res) => {
  res.json({ success: true, message: 'OK', data: formatUser(req.user) });
};

// PUT /user/profile
exports.updateProfile = async (req, res) => {
  try {
    const { name, phone } = req.body;
    const { rows: [user] } = await query(
      'UPDATE users SET name=COALESCE($1,name), phone=COALESCE($2,phone), updated_at=NOW() WHERE id=$3 RETURNING *',
      [name, phone, req.user.id]
    );
    res.json({ success: true, message: 'Profil diperbarui', data: formatUser(user) });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /user/avatar (multipart)
exports.uploadAvatar = async (req, res) => {
  try {
    if (!req.file) return res.status(400).json({ success: false, message: 'File tidak ditemukan' });

    const avatarUrl = `/uploads/${req.file.filename}`;
    const { rows: [user] } = await query(
      'UPDATE users SET avatar=$1, updated_at=NOW() WHERE id=$2 RETURNING *',
      [avatarUrl, req.user.id]
    );
    res.json({ success: true, message: 'Avatar diperbarui', data: formatUser(user) });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// PUT /user/change-password
exports.changePassword = async (req, res) => {
  try {
    const { old_password, new_password } = req.body;
    const { rows: [user] } = await query('SELECT password FROM users WHERE id=$1', [req.user.id]);

    if (!user.password) return res.status(400).json({ success: false, message: 'Akun ini tidak menggunakan password' });

    const valid = await bcrypt.compare(old_password, user.password);
    if (!valid) return res.status(401).json({ success: false, message: 'Password lama salah' });

    const hash = await bcrypt.hash(new_password, 10);
    await query('UPDATE users SET password=$1, updated_at=NOW() WHERE id=$2', [hash, req.user.id]);
    res.json({ success: true, message: 'Password berhasil diubah', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
