
package com.example.currencyconverter;

import java.util.List;

public class CurrencyController {

    private final CurrencyModel model;

    public CurrencyController() {
        model = new CurrencyModel();
    }

    public List<CurrencyInfo> getCurrencies() {
        return model.getCurrencies();
    }

    public double convert(double amount, String fromCurrency, String toCurrency) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Enter a valid positive amount.");
        }

        CurrencyInfo from = model.getCurrency(fromCurrency);
        CurrencyInfo to = model.getCurrency(toCurrency);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Please select valid currencies.");
        }

        return amount * from.getRateToUSD() / to.getRateToUSD();
    }
}
