-- PostgreSQL Schema for SaaS/E-commerce Synthetic Dataset
-- Generated on: 2026-01-27 11:19:59

-- Drop tables if they exist (in reverse dependency order)
DROP TABLE IF EXISTS transactions CASCADE;
DROP TABLE IF EXISTS tickets CASCADE;
DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS users CASCADE;

-- Users table
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    first_name TEXT NOT NULL,
    last_name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    signup_date TIMESTAMP NOT NULL,
    region TEXT NOT NULL CHECK (region IN ('East', 'West', 'North', 'South')),
    plan_type TEXT NOT NULL CHECK (plan_type IN ('Free', 'Pro', 'Enterprise')),
    referral_source TEXT NOT NULL CHECK (referral_source IN ('Ads', 'Referral', 'Organic')),
    last_active_date TIMESTAMP NOT NULL
);

-- Orders table
CREATE TABLE orders (
    order_id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id),
    amount NUMERIC(10,2) NOT NULL,
    category TEXT NOT NULL CHECK (category IN ('Electronics', 'Apparel', 'Home', 'Books')),
    region TEXT NOT NULL,
    order_date TIMESTAMP NOT NULL,
    refund_flag BOOLEAN NOT NULL DEFAULT FALSE
);

-- Tickets table
CREATE TABLE tickets (
    ticket_id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id),
    category TEXT NOT NULL CHECK (category IN ('Login', 'Payment', 'Bug', 'Feature')),
    created_date TIMESTAMP NOT NULL,
    app_version TEXT NOT NULL CHECK (app_version IN ('v2.1', 'v2.2', 'v2.3')),
    resolved_days INT NOT NULL
);

-- Transactions table
CREATE TABLE transactions (
    txn_id SERIAL PRIMARY KEY,
    order_id INT NOT NULL REFERENCES orders(order_id),
    payment_method TEXT NOT NULL CHECK (payment_method IN ('Card', 'UPI', 'NetBanking')),
    status TEXT NOT NULL CHECK (status IN ('Success', 'Failed', 'Refunded')),
    txn_date TIMESTAMP NOT NULL
);

-- Indexes for better query performance
CREATE INDEX idx_users_region ON users(region);
CREATE INDEX idx_users_plan_type ON users(plan_type);
CREATE INDEX idx_users_signup_date ON users(signup_date);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_orders_user_id ON orders(user_id);
CREATE INDEX idx_orders_date ON orders(order_date);
CREATE INDEX idx_orders_category ON orders(category);
CREATE INDEX idx_tickets_user_id ON tickets(user_id);
CREATE INDEX idx_tickets_date ON tickets(created_date);
CREATE INDEX idx_tickets_version ON tickets(app_version);
CREATE INDEX idx_transactions_order_id ON transactions(order_id);
CREATE INDEX idx_transactions_date ON transactions(txn_date);
CREATE INDEX idx_transactions_status ON transactions(status);
