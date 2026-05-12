const express = require('express');
const router = express.Router();
const { auth } = require('../middleware/auth');
const c = require('../controllers/authController');

router.post('/register',        c.register);
router.post('/login',           c.login);
router.post('/logout',          auth, c.logout);
router.post('/refresh',         c.refresh);
router.post('/otp/send',        c.sendOtp);
router.post('/otp/verify',      c.verifyOtp);
router.post('/google',          c.loginGoogle);
router.post('/forgot-password', c.forgotPassword);
router.post('/reset-password',  c.resetPassword);

module.exports = router;
