
-- =========================
-- INVENTORY & WAREHOUSE SCHEMA
-- =========================

CREATE TABLE warehouses (
    warehouse_id SERIAL PRIMARY KEY,
    warehouse_name TEXT NOT NULL,
    location TEXT NOT NULL CHECK (location IN ('East', 'West', 'North', 'South')),
    capacity INT NOT NULL
);

CREATE TABLE inventory_levels (
    record_id SERIAL PRIMARY KEY,
    warehouse_id INT NOT NULL REFERENCES warehouses(warehouse_id),
    product_category TEXT NOT NULL CHECK (
        product_category IN ('Electronics', 'Apparel', 'Home', 'Books')
    ),
    stock_count INT NOT NULL,
    last_updated TIMESTAMP NOT NULL
);

-- =========================
-- DATASET
-- =========================

INSERT INTO warehouses (warehouse_name, location, capacity) VALUES
('East Hub',  'East',  1000),
('West Hub',  'West',  1200),
('North Hub', 'North', 800),
('South Hub', 'South', 900);


INSERT INTO inventory_levels (warehouse_id, product_category, stock_count, last_updated) VALUES

-- Day 1
(1, 'Electronics', 700, '2026-01-01'),
(1, 'Apparel',     150, '2026-01-01'),
(1, 'Home',        100, '2026-01-01'),
(1, 'Books',        50, '2026-01-01'),

(2, 'Electronics', 200, '2026-01-01'),
(2, 'Apparel',     700, '2026-01-01'),
(2, 'Home',        150, '2026-01-01'),
(2, 'Books',       100, '2026-01-01'),

(3, 'Electronics', 150, '2026-01-01'),
(3, 'Apparel',     100, '2026-01-01'),
(3, 'Home',         80, '2026-01-01'),
(3, 'Books',        60, '2026-01-01'),

(4, 'Electronics', 300, '2026-01-01'),
(4, 'Apparel',     250, '2026-01-01'),
(4, 'Home',        200, '2026-01-01'),
(4, 'Books',       150, '2026-01-01'),

-- Day 2
(1, 'Electronics', 650, '2026-01-10'),
(1, 'Apparel',     180, '2026-01-10'),
(1, 'Home',        120, '2026-01-10'),
(1, 'Books',        70, '2026-01-10'),

(2, 'Electronics', 220, '2026-01-10'),
(2, 'Apparel',     680, '2026-01-10'),
(2, 'Home',        170, '2026-01-10'),
(2, 'Books',       110, '2026-01-10'),

(3, 'Electronics', 130, '2026-01-10'),
(3, 'Apparel',      90, '2026-01-10'),
(3, 'Home',         70, '2026-01-10'),
(3, 'Books',        50, '2026-01-10'),

(4, 'Electronics', 320, '2026-01-10'),
(4, 'Apparel',     240, '2026-01-10'),
(4, 'Home',        210, '2026-01-10'),
(4, 'Books',       160, '2026-01-10');
