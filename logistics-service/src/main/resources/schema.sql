CREATE TABLE IF NOT EXISTS driver_locations (
  driver_id BIGINT PRIMARY KEY,
  location POINT NOT NULL SRID 4326,
  updated_at TIMESTAMP NOT NULL,
  SPATIAL INDEX idx_driver_location (location)
);
