
package com.example.currencyconverter;

import java.util.ArrayList;
import java.util.List;

public class CurrencyModel {

    private final List<CurrencyInfo> currencies;

    public CurrencyModel() {

        currencies = new ArrayList<>();

        // Add available currencies
        currencies.add(new CurrencyInfo("USD", "US Dollar", 1.0));
        currencies.add(new CurrencyInfo("EUR", "Euro", 1.08));
        currencies.add(new CurrencyInfo("GBP", "British Pound", 1.27));
        currencies.add(new CurrencyInfo("SEK", "Swedish Krona", 0.095));
        currencies.add(new CurrencyInfo("JPY", "Japanese Yen", 0.0067));
        currencies.add(new CurrencyInfo("CAD", "Canadian Dollar", 0.72));
        currencies.add(new CurrencyInfo("CHF", "Swiss Franc", 1.12));
    }

    // Return all available currencies
    public List<CurrencyInfo> getCurrencies() {
        return currencies;
    }

    // Find a currency by its abbreviation
    public CurrencyInfo getCurrency(String abbreviation) {

        for (CurrencyInfo currency : currencies) {

            if (currency.getAbbreviation().equalsIgnoreCase(abbreviation)) {
                return currency;
            }
        }

        return null;
    }
}
