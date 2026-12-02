
package com.example.currencyconverter.dao;

import com.example.currencyconverter.datasource.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) throws SQLException {

        String sql = """
                SELECT conversion_rate
                FROM currencies
                WHERE abbreviation = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, abbreviation);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getDouble("conversion_rate");
                }

                throw new SQLException("Currency not found: " + abbreviation);
            }
        }
    }

    public List<String> getAllCurrencyAbbreviations() throws SQLException {

        String sql = """
                SELECT abbreviation
                FROM currencies
                ORDER BY abbreviation
                """;

        List<String> currencies = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                currencies.add(resultSet.getString("abbreviation"));
            }
        }

        return currencies;
    }
}
