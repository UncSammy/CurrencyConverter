
-- 1. Drop the previous database
DROP DATABASE IF EXISTS currency_converter;

-- 2. Create the database
CREATE DATABASE currency_converter;

USE currency_converter;

-- 3. Create the currencies table
CREATE TABLE currencies (
                            abbreviation VARCHAR(3) PRIMARY KEY,
                            name VARCHAR(50) NOT NULL,
                            conversion_rate DECIMAL(18, 8) NOT NULL
);

-- 4. Insert currencies
-- Rates based on ECB reference rates from 2026-12-01
INSERT INTO currencies (abbreviation, name, conversion_rate) VALUES
                                                                 ('USD', 'US Dollar', 1.00000000),
                                                                 ('EUR', 'Euro', 1.09070000),
                                                                 ('GBP', 'British Pound', 1.30560000),
                                                                 ('JPY', 'Japanese Yen', 0.00625514),
                                                                 ('SEK', 'Swedish Krona', 0.09741872),
                                                                 ('NOK', 'Norwegian Krone', 0.10208100),
                                                                 ('CAD', 'Canadian Dollar', 0.70141479),
                                                                 ('AUD', 'Australian Dollar', 0.66493995),
                                                                 ('CHF', 'Swiss Franc', 1.18644300);

-- 5. Drop appuser if it already exists
DROP USER IF EXISTS 'appuser'@'localhost';

-- 6. Create appuser
CREATE USER 'appuser'@'localhost'
IDENTIFIED BY 'CurrencyApp2026!';

-- 7. Grant only the privileges needed by the application
GRANT SELECT ON currency_converter.*
    TO 'appuser'@'localhost';
