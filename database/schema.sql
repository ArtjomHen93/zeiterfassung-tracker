CREATE DATABASE IF NOT EXISTS zeiterfassung_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE zeiterfassung_db;

CREATE TABLE IF NOT EXISTS work_entries (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    work_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    break_minutes INT NOT NULL DEFAULT 0,
    note VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);