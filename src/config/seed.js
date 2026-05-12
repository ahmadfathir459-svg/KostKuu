require('dotenv').config();
const bcrypt = require('bcryptjs');
const { pool } = require('./db');

async function seed() {
  console.log('🌱 Seeding database...');
  const client = await pool.connect();
  try {
    await client.query('BEGIN');

    const hash = await bcrypt.hash('password123', 10);

    // Users
    const { rows: [pencari] } = await client.query(`
      INSERT INTO users (name, email, phone, password, role, is_verified)
      VALUES ('Budi Santoso', 'budi@example.com', '081234567890', $1, 'pencari', true)
      ON CONFLICT (email) DO UPDATE SET name = EXCLUDED.name
      RETURNING id
    `, [hash]);

    const { rows: [pemilik] } = await client.query(`
      INSERT INTO users (name, email, phone, password, role, is_verified)
      VALUES ('Siti Pemilik', 'siti@example.com', '089876543210', $1, 'pemilik', true)
      ON CONFLICT (email) DO UPDATE SET name = EXCLUDED.name
      RETURNING id
    `, [hash]);

    // Kost
    const kosts = [
      { title: 'Kost Putri Bahagia', city: 'Makassar', type: 'putri', price: 800000, lat: -5.1477, lng: 119.4327, facilities: ['WiFi','AC','Kamar Mandi Dalam'], featured: true },
      { title: 'Kost Putra Mandiri', city: 'Makassar', type: 'putra', price: 600000, lat: -5.1500, lng: 119.4300, facilities: ['WiFi','Parkir','CCTV'], featured: false },
      { title: 'Kost Campur Damai', city: 'Makassar', type: 'campur', price: 700000, lat: -5.1450, lng: 119.4350, facilities: ['WiFi','AC','Dapur'], featured: true },
    ];

    for (const k of kosts) {
      await client.query(`
        INSERT INTO kost (owner_id, title, description, address, city, lat, lng, price, type, size, facilities, is_featured, photos)
        VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11, $12, $13)
        ON CONFLICT DO NOTHING
      `, [
        pemilik.id, k.title,
        `Kost ${k.type} nyaman di ${k.city} dengan berbagai fasilitas lengkap.`,
        `Jl. Contoh No. ${Math.floor(Math.random()*100)+1}, ${k.city}`,
        k.city, k.lat, k.lng, k.price, k.type, 12 + Math.floor(Math.random()*8),
        k.facilities, k.featured,
        ['https://picsum.photos/seed/' + Math.random() + '/400/300']
      ]);
    }

    await client.query('COMMIT');
    console.log('✅ Seed complete!');
    console.log('📧 Test accounts:');
    console.log('   Pencari : budi@example.com / password123');
    console.log('   Pemilik : siti@example.com / password123');
  } catch (err) {
    await client.query('ROLLBACK');
    console.error('❌ Seed failed:', err.message);
    throw err;
  } finally {
    client.release();
    await pool.end();
  }
}

seed().catch(() => process.exit(1));
