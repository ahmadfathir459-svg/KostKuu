const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const { v4: uuidv4 } = require('uuid');
const { query } = require('../config/db');

const signTokens = (userId) => ({
  token: jwt.sign({ userId }, process.env.JWT_SECRET, { expiresIn: process.env.JWT_EXPIRES_IN || '7d' }),
  refreshToken: jwt.sign({ userId }, process.env.JWT_REFRESH_SECRET, { expiresIn: process.env.JWT_REFRESH_EXPIRES_IN || '30d' })
});

const formatUser = (u) => ({
  id: u.id, name: u.name, email: u.email, phone: u.phone,
  role: u.role, avatar: u.avatar, is_verified: u.is_verified, created_at: u.created_at
});

// POST /auth/register
exports.register = async (req, res) => {
  try {
    const { name, email, phone, password, role } = req.body;

    const { rows: existing } = await query('SELECT id FROM users WHERE email=$1 OR phone=$2', [email, phone]);
    if (existing.length) return res.status(409).json({ success: false, message: 'Email atau nomor HP sudah terdaftar' });

    const hash = await bcrypt.hash(password, 10);
    const { rows: [user] } = await query(
      `INSERT INTO users (name, email, phone, password, role)
       VALUES ($1,$2,$3,$4,$5) RETURNING *`,
      [name, email, phone, hash, role || 'pencari']
    );

    const { token, refreshToken } = signTokens(user.id);
    res.status(201).json({ success: true, message: 'Registrasi berhasil', data: { token, refresh_token: refreshToken, user: formatUser(user) } });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/login
exports.login = async (req, res) => {
  try {
    const { email, password } = req.body;
    const { rows } = await query('SELECT * FROM users WHERE email=$1', [email]);
    if (!rows.length) return res.status(401).json({ success: false, message: 'Email atau password salah' });

    const user = rows[0];
    if (!user.password) return res.status(401).json({ success: false, message: 'Akun ini menggunakan login Google' });

    const valid = await bcrypt.compare(password, user.password);
    if (!valid) return res.status(401).json({ success: false, message: 'Email atau password salah' });

    await query('UPDATE users SET is_online=true, last_seen=NOW() WHERE id=$1', [user.id]);
    const { token, refreshToken } = signTokens(user.id);
    res.json({ success: true, message: 'Login berhasil', data: { token, refresh_token: refreshToken, user: formatUser(user) } });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/logout
exports.logout = async (req, res) => {
  try {
    await query('UPDATE users SET is_online=false, last_seen=NOW() WHERE id=$1', [req.user.id]);
    res.json({ success: true, message: 'Logout berhasil', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/refresh
exports.refresh = async (req, res) => {
  try {
    const header = req.headers.authorization;
    if (!header) return res.status(401).json({ success: false, message: 'Token tidak ditemukan' });

    const token = header.split(' ')[1];
    const decoded = jwt.verify(token, process.env.JWT_REFRESH_SECRET);
    const { rows } = await query('SELECT * FROM users WHERE id=$1', [decoded.userId]);
    if (!rows.length) return res.status(401).json({ success: false, message: 'User tidak ditemukan' });

    const tokens = signTokens(decoded.userId);
    res.json({ success: true, message: 'Token diperbarui', data: { token: tokens.token, refresh_token: tokens.refreshToken, user: formatUser(rows[0]) } });
  } catch (err) {
    res.status(401).json({ success: false, message: 'Refresh token tidak valid' });
  }
};

// POST /auth/otp/send
exports.sendOtp = async (req, res) => {
  try {
    const { email, phone } = req.body;
    const target = email || phone;
    const code = Math.floor(100000 + Math.random() * 900000).toString();
    const expires = new Date(Date.now() + (parseInt(process.env.OTP_EXPIRE_MINUTES) || 5) * 60 * 1000);

    await query('INSERT INTO otps (target, code, expires_at) VALUES ($1,$2,$3)', [target, code, expires]);

    // DEV: print to console. Production: send via SMS/email
    console.log(`📱 OTP for ${target}: ${code}`);

    res.json({ success: true, message: 'OTP terkirim', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/otp/verify
exports.verifyOtp = async (req, res) => {
  try {
    const { code, email, phone } = req.body;
    const target = email || phone;

    const { rows } = await query(
      `SELECT * FROM otps WHERE target=$1 AND code=$2 AND used=false AND expires_at > NOW()
       ORDER BY created_at DESC LIMIT 1`,
      [target, code]
    );
    if (!rows.length) return res.status(400).json({ success: false, message: 'OTP tidak valid atau sudah expired' });

    await query('UPDATE otps SET used=true WHERE id=$1', [rows[0].id]);
    await query('UPDATE users SET is_verified=true WHERE email=$1 OR phone=$1', [target]);

    res.json({ success: true, message: 'OTP verified', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/google
exports.loginGoogle = async (req, res) => {
  try {
    const { google_id, name, email, avatar } = req.body;
    let user;

    const { rows } = await query('SELECT * FROM users WHERE email=$1 OR google_id=$1', [email]);
    if (rows.length) {
      await query('UPDATE users SET google_id=$1, is_online=true WHERE id=$2', [google_id, rows[0].id]);
      user = { ...rows[0], google_id };
    } else {
      const { rows: [newUser] } = await query(
        `INSERT INTO users (name, email, google_id, avatar, is_verified, role)
         VALUES ($1,$2,$3,$4,true,'pencari') RETURNING *`,
        [name, email, google_id, avatar]
      );
      user = newUser;
    }

    const { token, refreshToken } = signTokens(user.id);
    res.json({ success: true, message: 'Login Google berhasil', data: { token, refresh_token: refreshToken, user: formatUser(user) } });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/forgot-password
exports.forgotPassword = async (req, res) => {
  try {
    const { email } = req.body;
    const { rows } = await query('SELECT id FROM users WHERE email=$1', [email]);
    if (!rows.length) return res.status(404).json({ success: false, message: 'Email tidak ditemukan' });

    const code = Math.floor(100000 + Math.random() * 900000).toString();
    const expires = new Date(Date.now() + 10 * 60 * 1000);
    await query('INSERT INTO otps (target, code, expires_at) VALUES ($1,$2,$3)', [email, code, expires]);

    console.log(`🔑 Reset password OTP for ${email}: ${code}`);
    res.json({ success: true, message: 'Kode reset password terkirim ke email', data: null });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /auth/reset-password
exports.resetPassword = async (req, res) => {
  try {
    const { email, code, new_password } = req.body;

    const { rows } = await query(
      `SELECT * FROM otps WHERE target=$1 AND code=$2 AND used=false AND expires_at > NOW()
       ORDER BY created_at DESC LIMIT 1`,
      [email, code]
    );
    if (!rows.length) return res.status(400).json({ success: false, message: 'Kode OTP tidak valid atau sudah expired' });

    await query('UPDATE otps SET used=true WHERE id=$1', [rows[0].id]);

    const hash = await bcrypt.hash(new_password, 10);
    await query('UPDATE users SET password=$1 WHERE email=$2', [hash, email]);

    res.json({ success: true, message: 'Password berhasil direset', data: null });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
