const express = require('express');
const router = express.Router();
const { auth } = require('../middleware/auth');
const c = require('../controllers/kostController');

router.get('/',          c.searchKost);
router.get('/featured',  c.getFeatured);
router.get('/nearby',    c.getNearby);
router.get('/favorites', auth, c.getFavorites);
router.get('/:id',       c.getDetail);
router.post('/:id/favorite', auth, c.toggleFavorite);

module.exports = router;
