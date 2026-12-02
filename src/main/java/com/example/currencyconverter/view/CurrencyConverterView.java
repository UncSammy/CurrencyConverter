
package com.example.currencyconverter.view;

import com.example.currencyconverter.controller.CurrencyController;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.Locale;

public class CurrencyConverterView extends Application {

    private CurrencyController controller;

    @Override
    public void start(Stage stage) {

        controller = new CurrencyController();

        Label title = new Label("Currency Converter");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label amountLabel = new Label("Amount:");
        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        Label fromLabel = new Label("From currency:");
        ComboBox<String> fromCurrency = new ComboBox<>();
        fromCurrency.setPromptText("Select currency");

        Label toLabel = new Label("To currency:");
        ComboBox<String> toCurrency = new ComboBox<>();
        toCurrency.setPromptText("Select currency");

        Label resultLabel = new Label("Converted amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false);

        Button convertButton = new Button("Convert");

        Label messageLabel = new Label(
                "Enter an amount and select currencies."
        );

        try {
            var currencies = controller.getCurrencyAbbreviations();

            fromCurrency.getItems().addAll(currencies);
            toCurrency.getItems().addAll(currencies);

            messageLabel.setText("Currencies loaded successfully.");

        } catch (SQLException e) {
            messageLabel.setText(
                    "Database error: Could not load currencies."
            );
            convertButton.setDisable(true);
        }

        convertButton.setOnAction(event -> {

            try {
                double amount = Double.parseDouble(
                        amountField.getText().trim().replace(",", ".")
                );

                double result = controller.convert(
                        amount,
                        fromCurrency.getValue(),
                        toCurrency.getValue()
                );

                resultField.setText(
                        String.format(Locale.US, "%.2f", result)
                );

                messageLabel.setText("Conversion successful!");

            } catch (NumberFormatException e) {
                resultField.clear();
                messageLabel.setText("Please enter a valid number.");

            } catch (IllegalArgumentException e) {
                resultField.clear();
                messageLabel.setText(e.getMessage());

            } catch (SQLException e) {
                resultField.clear();
                messageLabel.setText(
                        "Database error: Could not retrieve exchange rates."
                );
            }
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(25));
        grid.setHgap(12);
        grid.setVgap(15);

        grid.add(title, 0, 0, 2, 1);
        grid.add(amountLabel, 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(fromLabel, 0, 2);
        grid.add(fromCurrency, 1, 2);
        grid.add(toLabel, 0, 3);
        grid.add(toCurrency, 1, 3);
        grid.add(resultLabel, 0, 4);
        grid.add(resultField, 1, 4);
        grid.add(convertButton, 1, 5);
        grid.add(messageLabel, 0, 6, 2, 1);

        Scene scene = new Scene(grid, 450, 350);

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
