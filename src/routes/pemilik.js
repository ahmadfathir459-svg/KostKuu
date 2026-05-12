const express = require('express');
const router = express.Router();
const { auth, requireRole } = require('../middleware/auth');
const upload = require('../middleware/upload');
const c = require('../controllers/pemilikController');

router.use(auth, requireRole('pemilik', 'admin'));

// Dashboard
router.get('/dashboard',   c.getDashboard);
router.get('/pendapatan',  c.getPendapatan);

// Kamar
router.get('/kamar',                      c.getMyKamar);
router.post('/kamar',                     c.addKamar);
router.put('/kamar/:id',                  c.updateKamar);
router.delete('/kamar/:id',               c.deleteKamar);
router.put('/kamar/:id/status',           c.toggleKamarStatus);
router.post('/kamar/:id/photos', upload.single('photo'),  c.uploadPhoto);
router.post('/kamar/:id/video',  upload.single('video'),  c.uploadVideo);

// Penyewa
router.get('/penyewa',     c.getMyPenyewa);
router.post('/penyewa',    c.addPenyewa);
router.put('/penyewa/:id', c.updatePenyewa);
router.delete('/penyewa/:id', c.deletePenyewa);

// Tagihan
router.get('/tagihan',              c.getTagihan);
router.put('/tagihan/:id/lunas',    c.tandaiLunas);
router.post('/tagihan/:id/kirim',   c.kirimTagihan);

// Ulasan
router.get('/ulasan',               c.getMyUlasan);
router.post('/ulasan/:id/reply',    c.replyUlasan);

// Bookings pemilik
router.get('/bookings',                   c.getPemilikBookings);
router.put('/bookings/:id/confirm',       c.confirmBooking);
router.put('/bookings/:id/cancel',        c.cancelBooking);

module.exports = router;
