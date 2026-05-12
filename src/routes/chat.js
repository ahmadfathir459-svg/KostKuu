const express = require('express');
const router = express.Router();
const { auth } = require('../middleware/auth');
const c = require('../controllers/chatController');

router.use(auth);
router.get('/rooms',                  c.getChatRooms);
router.post('/rooms',                 c.startChat);
router.get('/rooms/:roomId/messages', c.getMessages);
router.post('/messages',              c.sendMessage);
router.put('/rooms/:roomId/read',     c.markAsRead);

module.exports = router;
