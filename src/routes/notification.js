const express = require('express');
const router = express.Router();
const { auth } = require('../middleware/auth');
const c = require('../controllers/notificationController');

router.use(auth);
router.get('/',           c.getNotifications);
router.put('/read-all',   c.markAllRead);
router.put('/:id/read',   c.markRead);

module.exports = router;
