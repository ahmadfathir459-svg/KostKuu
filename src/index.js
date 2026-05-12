require('dotenv').config();
const express = require('express');
const http = require('http');
const { Server } = require('socket.io');
const cors = require('cors');
const helmet = require('helmet');
const morgan = require('morgan');
const rateLimit = require('express-rate-limit');
const path = require('path');

const app = express();
const server = http.createServer(app);

// ── SOCKET.IO ──────────────────────────────────────────────
const io = new Server(server, {
  cors: { origin: '*', methods: ['GET', 'POST'] }
});
app.set('io', io);
require('./socket/chatSocket')(io);

// ── MIDDLEWARES ────────────────────────────────────────────
app.use(helmet({ crossOriginResourcePolicy: { policy: 'cross-origin' } }));
app.use(cors({ origin: '*', methods: ['GET','POST','PUT','DELETE','PATCH','OPTIONS'] }));
app.use(morgan(process.env.NODE_ENV === 'production' ? 'combined' : 'dev'));
app.use(express.json({ limit: '10mb' }));
app.use(express.urlencoded({ extended: true, limit: '10mb' }));

// Serve uploaded files
app.use('/uploads', express.static(path.join(__dirname, '..', process.env.UPLOAD_DIR || 'uploads')));

// Rate limiter – 100 req/min per IP (auth endpoints lebih ketat)
const limiter = rateLimit({ windowMs: 60 * 1000, max: 100, standardHeaders: true, legacyHeaders: false });
const authLimiter = rateLimit({ windowMs: 15 * 60 * 1000, max: 20, message: { success: false, message: 'Terlalu banyak percobaan, coba lagi nanti' } });
app.use(limiter);

// ── ROUTES ─────────────────────────────────────────────────
app.use('/auth',          authLimiter, require('./routes/auth'));
app.use('/kost',          require('./routes/kost'));
app.use('/bookings',      require('./routes/booking'));
app.use('/chat',          require('./routes/chat'));
app.use('/notifications', require('./routes/notification'));
app.use('/user',          require('./routes/user'));
app.use('/reviews',       require('./routes/review'));
app.use('/pemilik',       require('./routes/pemilik'));

// ── HEALTH CHECK ───────────────────────────────────────────
app.get('/', (req, res) => res.json({
  success: true,
  message: '🏠 KostKu API is running',
  version: '1.0.0',
  timestamp: new Date().toISOString()
}));

app.get('/health', async (req, res) => {
  try {
    const { query } = require('./config/db');
    await query('SELECT 1');
    res.json({ success: true, status: 'healthy', db: 'connected', uptime: process.uptime() });
  } catch (err) {
    res.status(503).json({ success: false, status: 'unhealthy', db: 'disconnected' });
  }
});

// ── 404 ────────────────────────────────────────────────────
app.use((req, res) => res.status(404).json({ success: false, message: `Route ${req.method} ${req.path} tidak ditemukan` }));

// ── GLOBAL ERROR HANDLER ───────────────────────────────────
app.use((err, req, res, next) => {
  console.error('🔥 Unhandled error:', err);
  res.status(err.status || 500).json({ success: false, message: err.message || 'Internal server error' });
});

// ── START ──────────────────────────────────────────────────
const PORT = process.env.PORT || 3000;
server.listen(PORT, () => {
  console.log(`\n🚀 KostKu Backend running on port ${PORT}`);
  console.log(`📍 Environment : ${process.env.NODE_ENV || 'development'}`);
  console.log(`🔗 Health check: http://localhost:${PORT}/health\n`);
});

module.exports = { app, server };
