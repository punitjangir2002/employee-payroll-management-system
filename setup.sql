-- ══════════════════════════════════════════════════════════════════════════════
--   EMPLOYEE PAYROLL SYSTEM — SQL Setup Script
--   Run this file ONCE in MySQL Workbench or the MySQL CLI before starting
--   the Java application.
--
--   Command to run in terminal:
--     mysql -u root -p < setup.sql
-- ══════════════════════════════════════════════════════════════════════════════


-- ── Step 1: Create the database ───────────────────────────────────────────────
CREATE DATABASE IF NOT EXISTS payroll_db;

-- ── Step 2: Select the database ───────────────────────────────────────────────
USE payroll_db;

-- ── Step 3: Drop old table if it exists (clean slate for testing) ─────────────
DROP TABLE IF EXISTS employees;

-- ── Step 4: Create the employees table ────────────────────────────────────────
CREATE TABLE employees (
    id         INT           NOT NULL AUTO_INCREMENT,   -- unique row identifier
    name       VARCHAR(100)  NOT NULL,                   -- employee full name
    type       VARCHAR(20)   NOT NULL,                   -- 'Full-time' or 'Part-time'
    salary     DOUBLE        NOT NULL DEFAULT 0.0,       -- gross monthly salary
    tax        DOUBLE        NOT NULL DEFAULT 0.0,       -- tax deducted
    net_salary DOUBLE        NOT NULL DEFAULT 0.0,       -- salary after tax

    PRIMARY KEY (id)
);

-- ── Step 5: Insert sample data (optional — for testing) ───────────────────────
INSERT INTO employees (name, type, salary, tax, net_salary) VALUES
  ('Rahul Sharma',    'Full-time',  75000.00,  7500.00, 67500.00),
  ('Priya Mehta',     'Full-time',  45000.00,  2250.00, 42750.00),
  ('Ankit Verma',     'Part-time',  18000.00,  1800.00, 16200.00),
  ('Sunita Rao',      'Full-time', 120000.00, 24000.00, 96000.00),
  ('Deepak Nair',     'Part-time',   9600.00,   960.00,  8640.00);

-- ── Step 6: Verify setup ──────────────────────────────────────────────────────
SELECT * FROM employees;

-- ══════════════════════════════════════════════════════════════════════════════
--   QUICK REFERENCE — Useful SQL queries to run manually
-- ══════════════════════════════════════════════════════════════════════════════

-- View all employees:
--   SELECT * FROM employees;

-- Search by ID:
--   SELECT * FROM employees WHERE id = 1;

-- Total payroll:
--   SELECT SUM(net_salary) AS total_payroll FROM employees;

-- Count by type:
--   SELECT type, COUNT(*) AS count FROM employees GROUP BY type;

-- Employees earning more than 50,000 net:
--   SELECT * FROM employees WHERE net_salary > 50000;
