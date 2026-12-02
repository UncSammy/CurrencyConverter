
package com.example.currencyconverter.entity;

public class CurrencyInfo {

    private final String abbreviation;
    private final String name;
    private final double rateToUSD;

    public CurrencyInfo(String abbreviation, String name, double rateToUSD) {
        this.abbreviation = abbreviation;
        this.name = name;
        this.rateToUSD = rateToUSD;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getName() {
        return name;
    }

    public double getRateToUSD() {
        return rateToUSD;
    }

    @Override
    public String toString() {
        return abbreviation + " - " + name;
    }
}
