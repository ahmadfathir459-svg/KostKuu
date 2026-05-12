const express = require('express');
const router = express.Router();
const { auth, requireRole } = require('../middleware/auth');
const c = require('../controllers/bookingController');

router.use(auth, requireRole('pencari'));
router.post('/',       c.createBooking);
router.get('/',        c.getMyBookings);
router.delete('/:id',  c.cancelBooking);

module.exports = router;
