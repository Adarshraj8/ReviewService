-- V4__add_phone_number_email_password_columns.sql

-- Add the 'phone_number', 'email', and 'password' columns to the 'passenger' table
ALTER TABLE passenger
    ADD COLUMN phone_number VARCHAR(255) NOT NULL,
    ADD COLUMN email VARCHAR(255) NOT NULL,
    ADD COLUMN password VARCHAR(255) NOT NULL;

-- Optionally, you can modify the 'name' column to ensure it's NOT NULL (if not already done)
ALTER TABLE passenger
    MODIFY COLUMN name VARCHAR(255) NOT NULL;
