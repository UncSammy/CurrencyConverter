
package com.example.currencyconverter;

import com.example.currencyconverter.datasource.DatabaseConnection;
import com.example.currencyconverter.entity.CurrencyInfo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CurrencyModel {

    private final List<CurrencyInfo> currencies;

    public CurrencyModel() {
        currencies = new ArrayList<>();
        loadCurrencies();
    }

    // Load currencies from MariaDB
    private void loadCurrencies() {

        String sql = "SELECT abbreviation, name, conversion_rate FROM currencies";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                String abbreviation = resultSet.getString("abbreviation");
                String name = resultSet.getString("name");
                double conversionRate = resultSet.getDouble("conversion_rate");

                currencies.add(
                        new CurrencyInfo(abbreviation, name, conversionRate)
                );
            }

            System.out.println("Currencies loaded: " + currencies.size());

        } catch (SQLException e) {
            System.err.println("Could not load currencies: " + e.getMessage());
        }
    }

    // Return all available currencies
    public List<CurrencyInfo> getCurrencies() {
        return new ArrayList<>(currencies);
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
