
USE currency_converter;

-- 1. Retrieve all currencies
SELECT * FROM currencies;

-- 2. Retrieve EUR
SELECT *
FROM currencies
WHERE abbreviation = 'EUR';

-- 3. Count all currencies
SELECT COUNT(*) AS currency_count
FROM currencies;

-- 4. Retrieve the currency with the highest exchange rate
SELECT *
FROM currencies
ORDER BY conversion_rate DESC
    LIMIT 1;
