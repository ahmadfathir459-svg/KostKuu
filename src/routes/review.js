const express = require('express');
const router = express.Router();
const { auth } = require('../middleware/auth');
const c = require('../controllers/reviewController');

router.use(auth);
router.post('/', c.submitReview);

module.exports = router;
