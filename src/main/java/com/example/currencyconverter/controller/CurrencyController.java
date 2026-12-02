
package com.example.currencyconverter.controller;

import com.example.currencyconverter.dao.CurrencyDao;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao;

    public CurrencyController() {
        currencyDao = new CurrencyDao();
    }

    public List<String> getCurrencyAbbreviations() throws SQLException {
        return currencyDao.getAllCurrencyAbbreviations();
    }

    public double convert(
            double amount,
            String fromCurrency,
            String toCurrency
    ) throws SQLException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Enter a valid positive amount."
            );
        }

        if (fromCurrency == null || toCurrency == null) {
            throw new IllegalArgumentException(
                    "Please select both currencies."
            );
        }

        double fromRate = currencyDao.getExchangeRate(fromCurrency);
        double toRate = currencyDao.getExchangeRate(toCurrency);

        double result = amount * fromRate / toRate;

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Conversion result is invalid."
            );
        }

        return result;
    }
}
