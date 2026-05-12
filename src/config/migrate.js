require('dotenv').config();
const { pool } = require('./db');

const schema = `
-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pg_trgm"; -- untuk full-text search cepat

-- ─────────────────────────────────────────
-- USERS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS users (
  id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  name        VARCHAR(100) NOT NULL,
  email       VARCHAR(150) UNIQUE NOT NULL,
  phone       VARCHAR(20) UNIQUE,
  password    TEXT,
  role        VARCHAR(20) NOT NULL DEFAULT 'pencari' CHECK (role IN ('pencari','pemilik','admin')),
  avatar      TEXT,
  is_verified BOOLEAN DEFAULT FALSE,
  google_id   TEXT,
  fcm_token   TEXT,
  is_online   BOOLEAN DEFAULT FALSE,
  last_seen   TIMESTAMP,
  created_at  TIMESTAMP DEFAULT NOW(),
  updated_at  TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_users_role  ON users(role);

-- ─────────────────────────────────────────
-- OTP
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS otps (
  id         UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  target     VARCHAR(150) NOT NULL, -- email or phone
  code       VARCHAR(6)   NOT NULL,
  expires_at TIMESTAMP    NOT NULL,
  used       BOOLEAN DEFAULT FALSE,
  created_at TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_otps_target ON otps(target);

-- ─────────────────────────────────────────
-- KOST
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS kost (
  id           UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  owner_id     UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  title        VARCHAR(200) NOT NULL,
  description  TEXT,
  address      TEXT NOT NULL,
  city         VARCHAR(100) NOT NULL,
  lat          DOUBLE PRECISION,
  lng          DOUBLE PRECISION,
  price        BIGINT NOT NULL,
  price_period VARCHAR(20) DEFAULT 'month',
  type         VARCHAR(20) NOT NULL CHECK (type IN ('putra','putri','campur')),
  size         INT,           -- m²
  facilities   TEXT[],        -- array of string
  photos       TEXT[],        -- array of URLs
  video_url    TEXT,
  is_available BOOLEAN DEFAULT TRUE,
  is_featured  BOOLEAN DEFAULT FALSE,
  rating       FLOAT DEFAULT 0,
  review_count INT   DEFAULT 0,
  created_at   TIMESTAMP DEFAULT NOW(),
  updated_at   TIMESTAMP DEFAULT NOW(),

  -- Full-text search vector
  search_vector TSVECTOR GENERATED ALWAYS AS (
    to_tsvector('indonesian', coalesce(title,'') || ' ' || coalesce(address,'') || ' ' || coalesce(city,'') || ' ' || coalesce(description,''))
  ) STORED
);
CREATE INDEX IF NOT EXISTS idx_kost_owner    ON kost(owner_id);
CREATE INDEX IF NOT EXISTS idx_kost_city     ON kost(city);
CREATE INDEX IF NOT EXISTS idx_kost_available ON kost(is_available);
CREATE INDEX IF NOT EXISTS idx_kost_search   ON kost USING GIN(search_vector);
CREATE INDEX IF NOT EXISTS idx_kost_location ON kost(lat, lng);
CREATE INDEX IF NOT EXISTS idx_kost_price    ON kost(price);

-- ─────────────────────────────────────────
-- REVIEWS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS reviews (
  id         UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  kost_id    UUID NOT NULL REFERENCES kost(id) ON DELETE CASCADE,
  user_id    UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  rating     FLOAT NOT NULL CHECK (rating >= 1 AND rating <= 5),
  comment    TEXT,
  photos     TEXT[],
  reply      TEXT,           -- reply dari pemilik
  created_at TIMESTAMP DEFAULT NOW(),
  UNIQUE(kost_id, user_id)   -- satu user satu review per kost
);
CREATE INDEX IF NOT EXISTS idx_reviews_kost ON reviews(kost_id);

-- Trigger: update rating kost otomatis
CREATE OR REPLACE FUNCTION update_kost_rating()
RETURNS TRIGGER AS $$
BEGIN
  UPDATE kost SET
    rating = (SELECT COALESCE(AVG(rating), 0) FROM reviews WHERE kost_id = COALESCE(NEW.kost_id, OLD.kost_id)),
    review_count = (SELECT COUNT(*) FROM reviews WHERE kost_id = COALESCE(NEW.kost_id, OLD.kost_id)),
    updated_at = NOW()
  WHERE id = COALESCE(NEW.kost_id, OLD.kost_id);
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trigger_update_kost_rating ON reviews;
CREATE TRIGGER trigger_update_kost_rating
AFTER INSERT OR UPDATE OR DELETE ON reviews
FOR EACH ROW EXECUTE FUNCTION update_kost_rating();

-- ─────────────────────────────────────────
-- FAVORITES
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS favorites (
  user_id    UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  kost_id    UUID NOT NULL REFERENCES kost(id)  ON DELETE CASCADE,
  created_at TIMESTAMP DEFAULT NOW(),
  PRIMARY KEY (user_id, kost_id)
);

-- ─────────────────────────────────────────
-- NEARBY PLACES
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS nearby_places (
  id       UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  kost_id  UUID NOT NULL REFERENCES kost(id) ON DELETE CASCADE,
  name     VARCHAR(200) NOT NULL,
  type     VARCHAR(50),  -- campus/market/hospital/mall
  distance DOUBLE PRECISION  -- km
);
CREATE INDEX IF NOT EXISTS idx_nearby_kost ON nearby_places(kost_id);

-- ─────────────────────────────────────────
-- BOOKINGS (Survei)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS bookings (
  id            UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  kost_id       UUID NOT NULL REFERENCES kost(id) ON DELETE CASCADE,
  user_id       UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  status        VARCHAR(20) DEFAULT 'pending' CHECK (status IN ('pending','confirmed','cancelled','done')),
  schedule_date DATE NOT NULL,
  schedule_time TIME NOT NULL,
  notes         TEXT,
  created_at    TIMESTAMP DEFAULT NOW(),
  updated_at    TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_bookings_user    ON bookings(user_id);
CREATE INDEX IF NOT EXISTS idx_bookings_kost    ON bookings(kost_id);
CREATE INDEX IF NOT EXISTS idx_bookings_status  ON bookings(status);

-- ─────────────────────────────────────────
-- CHAT ROOMS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS chat_rooms (
  id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  kost_id     UUID REFERENCES kost(id) ON DELETE SET NULL,
  user1_id    UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  user2_id    UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  last_message_id UUID,  -- FK di-add setelah tabel messages dibuat
  updated_at  TIMESTAMP DEFAULT NOW(),
  created_at  TIMESTAMP DEFAULT NOW(),
  UNIQUE(user1_id, user2_id, kost_id)
);
CREATE INDEX IF NOT EXISTS idx_rooms_user1 ON chat_rooms(user1_id);
CREATE INDEX IF NOT EXISTS idx_rooms_user2 ON chat_rooms(user2_id);

-- ─────────────────────────────────────────
-- CHAT MESSAGES
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS chat_messages (
  id         UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  room_id    UUID NOT NULL REFERENCES chat_rooms(id) ON DELETE CASCADE,
  sender_id  UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  content    TEXT NOT NULL,
  type       VARCHAR(20) DEFAULT 'text' CHECK (type IN ('text','image','location')),
  is_read    BOOLEAN DEFAULT FALSE,
  created_at TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_messages_room   ON chat_messages(room_id);
CREATE INDEX IF NOT EXISTS idx_messages_sender ON chat_messages(sender_id);
CREATE INDEX IF NOT EXISTS idx_messages_read   ON chat_messages(room_id, is_read);

-- Add FK last_message_id
ALTER TABLE chat_rooms ADD CONSTRAINT fk_last_message
  FOREIGN KEY (last_message_id) REFERENCES chat_messages(id) ON DELETE SET NULL
  DEFERRABLE INITIALLY DEFERRED;

-- ─────────────────────────────────────────
-- NOTIFICATIONS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS notifications (
  id         UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  user_id    UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  title      VARCHAR(200) NOT NULL,
  body       TEXT,
  type       VARCHAR(50) CHECK (type IN ('chat','booking','payment','promo','system')),
  data       JSONB DEFAULT '{}',
  is_read    BOOLEAN DEFAULT FALSE,
  created_at TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_notif_user ON notifications(user_id);
CREATE INDEX IF NOT EXISTS idx_notif_read ON notifications(user_id, is_read);

-- ─────────────────────────────────────────
-- PENYEWA (tenant management by owner)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS penyewa (
  id          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  user_id     UUID REFERENCES users(id) ON DELETE SET NULL,
  kost_id     UUID NOT NULL REFERENCES kost(id) ON DELETE CASCADE,
  room_number VARCHAR(20),
  start_date  DATE NOT NULL,
  end_date    DATE,
  status      VARCHAR(20) DEFAULT 'active' CHECK (status IN ('active','expired','terminated')),
  ktp_url     TEXT,
  created_at  TIMESTAMP DEFAULT NOW(),
  updated_at  TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_penyewa_kost   ON penyewa(kost_id);
CREATE INDEX IF NOT EXISTS idx_penyewa_status ON penyewa(status);

-- ─────────────────────────────────────────
-- TAGIHAN (bills)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS tagihan (
  id            UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  penyewa_id    UUID NOT NULL REFERENCES penyewa(id) ON DELETE CASCADE,
  amount        BIGINT NOT NULL,
  month         VARCHAR(20) NOT NULL,  -- e.g. "Januari"
  year          INT NOT NULL,
  status        VARCHAR(20) DEFAULT 'unpaid' CHECK (status IN ('paid','unpaid','overdue')),
  due_date      DATE,
  paid_date     DATE,
  payment_proof TEXT,
  created_at    TIMESTAMP DEFAULT NOW(),
  updated_at    TIMESTAMP DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_tagihan_penyewa ON tagihan(penyewa_id);
CREATE INDEX IF NOT EXISTS idx_tagihan_status  ON tagihan(status);

-- ─────────────────────────────────────────
-- updated_at auto-trigger
-- ─────────────────────────────────────────
CREATE OR REPLACE FUNCTION set_updated_at()
RETURNS TRIGGER AS $$
BEGIN NEW.updated_at = NOW(); RETURN NEW; END;
$$ LANGUAGE plpgsql;

DO $$ DECLARE t TEXT;
BEGIN
  FOR t IN SELECT unnest(ARRAY['users','kost','bookings','penyewa','tagihan']) LOOP
    EXECUTE format('DROP TRIGGER IF EXISTS trg_updated_%1$s ON %1$s', t);
    EXECUTE format('CREATE TRIGGER trg_updated_%1$s BEFORE UPDATE ON %1$s FOR EACH ROW EXECUTE FUNCTION set_updated_at()', t);
  END LOOP;
END $$;
`;

async function migrate() {
  console.log('🚀 Running migrations...');
  try {
    await pool.query(schema);
    console.log('✅ Migration complete!');
  } catch (err) {
    console.error('❌ Migration failed:', err.message);
    throw err;
  } finally {
    await pool.end();
  }
}

migrate().catch(() => process.exit(1));
