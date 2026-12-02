
package com.example.currencyconverter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Locale;

public class CurrencyConverterView extends Application {

    private final CurrencyController controller = new CurrencyController();

    @Override
    public void start(Stage stage) {

        Label title = new Label("Currency Converter");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label amountLabel = new Label("Amount:");
        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        Label fromLabel = new Label("From currency:");
        ComboBox<CurrencyInfo> fromCurrency = new ComboBox<>();
        fromCurrency.getItems().addAll(controller.getCurrencies());
        fromCurrency.setPromptText("Select currency");

        Label toLabel = new Label("To currency:");
        ComboBox<CurrencyInfo> toCurrency = new ComboBox<>();
        toCurrency.getItems().addAll(controller.getCurrencies());
        toCurrency.setPromptText("Select currency");

        Label resultLabel = new Label("Converted amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false);

        Button convertButton = new Button("Convert");

        Label messageLabel = new Label(
                "Select currencies and enter an amount."
        );

        if (controller.getCurrencies().isEmpty()) {
            messageLabel.setText(
                    "No currencies found. Check your database connection."
            );
            convertButton.setDisable(true);
        }

        convertButton.setOnAction(event -> {

            try {
                double amount = Double.parseDouble(
                        amountField.getText().trim().replace(",", ".")
                );

                if (fromCurrency.getValue() == null ||
                        toCurrency.getValue() == null) {

                    throw new IllegalArgumentException(
                            "Please select both currencies."
                    );
                }

                double result = controller.convert(
                        amount,
                        fromCurrency.getValue().getAbbreviation(),
                        toCurrency.getValue().getAbbreviation()
                );

                resultField.setText(
                        String.format(Locale.US, "%.2f", result)
                );

                messageLabel.setText("Conversion successful!");

            } catch (NumberFormatException e) {

                messageLabel.setText(
                        "Please enter a valid number."
                );
                resultField.clear();

            } catch (IllegalArgumentException e) {

                messageLabel.setText(e.getMessage());
                resultField.clear();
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
