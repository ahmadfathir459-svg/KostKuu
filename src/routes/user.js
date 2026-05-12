const express = require('express');
const router = express.Router();
const { auth } = require('../middleware/auth');
const upload = require('../middleware/upload');
const c = require('../controllers/userController');

router.use(auth);
router.get('/profile',          c.getProfile);
router.put('/profile',          c.updateProfile);
router.put('/avatar',           upload.single('avatar'), c.uploadAvatar);
router.put('/change-password',  c.changePassword);

module.exports = router;
