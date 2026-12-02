
package com.example.currencyconverter.controller;

import com.example.currencyconverter.dao.CurrencyDao;
import com.example.currencyconverter.dao.TransactionDao;
import com.example.currencyconverter.entity.Currency;

import java.math.BigDecimal;
import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao;
    private final TransactionDao transactionDao;

    public CurrencyController() {
        currencyDao = new CurrencyDao();
        transactionDao = new TransactionDao();
    }

    public List<String> getCurrencyAbbreviations() {
        return currencyDao.getAllCurrencyAbbreviations();
    }

    public double convert(double amount, String fromCurrency, String toCurrency) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Enter a valid positive amount.");
        }

        if (fromCurrency == null || toCurrency == null) {
            throw new IllegalArgumentException("Please select both currencies.");
        }

        double fromRate = currencyDao.getExchangeRate(fromCurrency);
        double toRate = currencyDao.getExchangeRate(toCurrency);

        double result = amount * fromRate / toRate;

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException("Conversion result is invalid.");
        }

        return result;
    }

    public void saveTransaction(double amount, String from, String to) {
        transactionDao.saveTransaction(amount, from, to);
    }

    public void addCurrency(String abbreviation, String name, BigDecimal conversionRate) {
        if (abbreviation == null || !abbreviation.trim().matches("[A-Za-z]{3}")) {
            throw new IllegalArgumentException("Abbreviation must contain exactly 3 letters.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Currency name is required.");
        }

        if (conversionRate == null || conversionRate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Conversion rate must be greater than zero.");
        }

        Currency currency = new Currency(
                abbreviation.trim().toUpperCase(),
                name.trim(),
                conversionRate
        );

        currencyDao.addCurrency(currency);
    }
}
