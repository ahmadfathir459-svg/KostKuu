const { query } = require('../config/db');

// Helper: haversine distance (km)
const haversine = (lat1, lng1, lat2, lng2) => {
  const R = 6371;
  const dLat = (lat2 - lat1) * Math.PI / 180;
  const dLng = (lng2 - lng1) * Math.PI / 180;
  const a = Math.sin(dLat/2)**2 + Math.cos(lat1*Math.PI/180)*Math.cos(lat2*Math.PI/180)*Math.sin(dLng/2)**2;
  return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
};

const selectKostFields = (userLat, userLng) => `
  k.*,
  json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner
  ${userLat && userLng ? `, ${haversine}(${userLat}, ${userLng}, k.lat, k.lng) AS distance` : ', null::float AS distance'}
`;

const buildKostQuery = () => `
  FROM kost k
  JOIN users u ON u.id = k.owner_id
`;

// GET /kost
exports.searchKost = async (req, res) => {
  try {
    const {
      query: q = '', city = '', lat, lng, radius = 5,
      min_price = 0, max_price = 99999999,
      type = 'all', min_size = 0, min_rating = 0,
      sort_by = 'newest', page = 1, limit = 10, facilities
    } = req.query;

    const params = [];
    const conditions = ['k.is_available = true'];
    let idx = 1;

    if (q) {
      conditions.push(`k.search_vector @@ plainto_tsquery('indonesian', $${idx++})`);
      params.push(q);
    }
    if (city) {
      conditions.push(`k.city ILIKE $${idx++}`);
      params.push(`%${city}%`);
    }
    if (type !== 'all') {
      conditions.push(`k.type = $${idx++}`);
      params.push(type);
    }
    conditions.push(`k.price BETWEEN $${idx++} AND $${idx++}`);
    params.push(min_price, max_price);

    if (min_size > 0) {
      conditions.push(`k.size >= $${idx++}`);
      params.push(min_size);
    }
    if (min_rating > 0) {
      conditions.push(`k.rating >= $${idx++}`);
      params.push(min_rating);
    }
    if (facilities) {
      const facilityList = Array.isArray(facilities) ? facilities : [facilities];
      conditions.push(`k.facilities @> $${idx++}::text[]`);
      params.push(facilityList);
    }

    // Geo filter
    if (lat && lng) {
      conditions.push(`
        ( 6371 * acos( cos(radians($${idx++})) * cos(radians(k.lat)) *
          cos(radians(k.lng) - radians($${idx++})) +
          sin(radians($${idx-1})) * sin(radians(k.lat)) ) ) <= $${idx++}
      `);
      params.push(lat, lng, radius);
    }

    const where = 'WHERE ' + conditions.join(' AND ');

    // Count
    const { rows: [{ count }] } = await query(
      `SELECT COUNT(*) ${buildKostQuery()} ${where}`, params
    );
    const total = parseInt(count);

    // Sort
    const sortMap = {
      nearest: lat && lng ? `( 6371 * acos( cos(radians(${lat})) * cos(radians(k.lat)) * cos(radians(k.lng) - radians(${lng})) + sin(radians(${lat})) * sin(radians(k.lat)) ) ) ASC` : 'k.created_at DESC',
      cheapest: 'k.price ASC',
      newest: 'k.created_at DESC',
      rating: 'k.rating DESC'
    };

    const offset = (parseInt(page) - 1) * parseInt(limit);
    const orderBy = sortMap[sort_by] || 'k.created_at DESC';

    const distanceExpr = lat && lng
      ? `( 6371 * acos( cos(radians(${lat})) * cos(radians(k.lat)) * cos(radians(k.lng) - radians(${lng})) + sin(radians(${lat})) * sin(radians(k.lat)) ) ) AS distance`
      : 'null::float AS distance';

    const limitIdx = idx++;
    const offsetIdx = idx++;
    params.push(parseInt(limit), offset);

    const { rows } = await query(`
      SELECT k.*, json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner,
      ${distanceExpr}
      ${buildKostQuery()} ${where}
      ORDER BY ${orderBy}
      LIMIT $${limitIdx} OFFSET $${offsetIdx}
    `, params);

    res.json({
      success: true,
      data: rows,
      total,
      page: parseInt(page),
      total_pages: Math.ceil(total / parseInt(limit))
    });
  } catch (err) {
    console.error(err);
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /kost/featured
exports.getFeatured = async (req, res) => {
  try {
    const { rows } = await query(`
      SELECT k.*, json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner,
      null::float AS distance
      FROM kost k JOIN users u ON u.id=k.owner_id
      WHERE k.is_featured=true AND k.is_available=true
      ORDER BY k.rating DESC LIMIT 10
    `);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /kost/nearby
exports.getNearby = async (req, res) => {
  try {
    const { lat, lng, radius = 5 } = req.query;
    if (!lat || !lng) return res.status(400).json({ success: false, message: 'lat dan lng diperlukan' });

    const { rows } = await query(`
      SELECT k.*,
        json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner,
        ( 6371 * acos( cos(radians($1)) * cos(radians(k.lat)) * cos(radians(k.lng) - radians($2)) + sin(radians($1)) * sin(radians(k.lat)) ) ) AS distance
      FROM kost k JOIN users u ON u.id=k.owner_id
      WHERE k.is_available=true
      HAVING ( 6371 * acos( cos(radians($1)) * cos(radians(k.lat)) * cos(radians(k.lng) - radians($2)) + sin(radians($1)) * sin(radians(k.lat)) ) ) <= $3
      ORDER BY distance ASC LIMIT 20
    `, [lat, lng, radius]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /kost/:id
exports.getDetail = async (req, res) => {
  try {
    const { id } = req.params;

    const { rows: [kost] } = await query(`
      SELECT k.*, json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner,
      null::float AS distance
      FROM kost k JOIN users u ON u.id=k.owner_id WHERE k.id=$1
    `, [id]);
    if (!kost) return res.status(404).json({ success: false, message: 'Kost tidak ditemukan' });

    const { rows: reviews } = await query(`
      SELECT r.*, json_build_object('id',u.id,'name',u.name,'email',u.email,'phone',u.phone,'role',u.role,'avatar',u.avatar,'is_verified',u.is_verified,'created_at',u.created_at) AS user
      FROM reviews r JOIN users u ON u.id=r.user_id
      WHERE r.kost_id=$1 ORDER BY r.created_at DESC LIMIT 20
    `, [id]);

    const { rows: nearbyPlaces } = await query(
      'SELECT name, type, distance FROM nearby_places WHERE kost_id=$1', [id]
    );

    const { rows: similarKost } = await query(`
      SELECT k.*, null::float AS distance,
      json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner
      FROM kost k JOIN users u ON u.id=k.owner_id
      WHERE k.type=$1 AND k.id!=$2 AND k.is_available=true
      ORDER BY k.rating DESC LIMIT 5
    `, [kost.type, id]);

    res.json({ success: true, message: 'OK', data: { kost, reviews, nearby_places: nearbyPlaces, similar_kost: similarKost } });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// GET /kost/favorites
exports.getFavorites = async (req, res) => {
  try {
    const { rows } = await query(`
      SELECT k.*, null::float AS distance,
      json_build_object('id',u.id,'name',u.name,'avatar',u.avatar,'is_online',u.is_online,'response_time','< 1 jam') AS owner
      FROM favorites f
      JOIN kost k ON k.id=f.kost_id
      JOIN users u ON u.id=k.owner_id
      WHERE f.user_id=$1 ORDER BY f.created_at DESC
    `, [req.user.id]);
    res.json({ success: true, message: 'OK', data: rows });
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};

// POST /kost/:id/favorite
exports.toggleFavorite = async (req, res) => {
  try {
    const { id } = req.params;
    const { rows: existing } = await query('SELECT * FROM favorites WHERE user_id=$1 AND kost_id=$2', [req.user.id, id]);

    if (existing.length) {
      await query('DELETE FROM favorites WHERE user_id=$1 AND kost_id=$2', [req.user.id, id]);
      res.json({ success: true, message: 'Dihapus dari favorit', data: null });
    } else {
      await query('INSERT INTO favorites (user_id, kost_id) VALUES ($1,$2)', [req.user.id, id]);
      res.json({ success: true, message: 'Ditambahkan ke favorit', data: null });
    }
  } catch (err) {
    res.status(500).json({ success: false, message: 'Server error' });
  }
};
