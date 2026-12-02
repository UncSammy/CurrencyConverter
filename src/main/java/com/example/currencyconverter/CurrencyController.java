
package com.example.currencyconverter;

import java.util.List;

public class CurrencyController {

    private final CurrencyModel model;

    public CurrencyController() {
        model = new CurrencyModel();
    }

    // Get all currencies loaded from the database
    public List<CurrencyInfo> getCurrencies() {
        return model.getCurrencies();
    }

    // Convert an amount from one currency to another
    public double convert(double amount, String fromCurrency, String toCurrency) {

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

        CurrencyInfo from = model.getCurrency(fromCurrency);
        CurrencyInfo to = model.getCurrency(toCurrency);

        if (from == null || to == null) {
            throw new IllegalArgumentException(
                    "Please select valid currencies."
            );
        }

        double result = amount
                * from.getRateToUSD()
                / to.getRateToUSD();

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Conversion result is invalid."
            );
        }

        return result;
    }
}
