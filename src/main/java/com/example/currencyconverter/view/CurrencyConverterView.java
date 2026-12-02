
package com.example.currencyconverter.view;

import com.example.currencyconverter.controller.CurrencyController;
import com.example.currencyconverter.datasource.JpaUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.util.List;

public class CurrencyConverterView {

    private final CurrencyController controller;

    private ComboBox<String> fromCurrencyBox;
    private ComboBox<String> toCurrencyBox;
    private TextField amountField;
    private Label resultLabel;
    private Label messageLabel;
    private Button convertButton;

    public CurrencyConverterView() {
        controller = new CurrencyController();
    }

    public void start(Stage primaryStage) {
        primaryStage.setTitle("Currency Converter");

        Label titleLabel = new Label("Currency Converter");

        amountField = new TextField();
        amountField.setPromptText("Enter amount");

        fromCurrencyBox = new ComboBox<>();
        toCurrencyBox = new ComboBox<>();

        fromCurrencyBox.setPromptText("From currency");
        toCurrencyBox.setPromptText("To currency");

        convertButton = new Button("Convert");
        Button addCurrencyButton = new Button("Add Currency");

        resultLabel = new Label("Result will appear here");
        messageLabel = new Label();

        convertButton.setOnAction(event -> convertCurrency());

        addCurrencyButton.setOnAction(event ->
                openAddCurrencyWindow(primaryStage)
        );

        VBox root = new VBox(
                12,
                titleLabel,
                amountField,
                fromCurrencyBox,
                toCurrencyBox,
                convertButton,
                resultLabel,
                messageLabel,
                addCurrencyButton
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        loadCurrencies();

        primaryStage.setScene(new Scene(root, 350, 450));
        primaryStage.show();
    }

    private void loadCurrencies() {
        try {
            List<String> currencies =
                    controller.getCurrencyAbbreviations();

            fromCurrencyBox.getItems().setAll(currencies);
            toCurrencyBox.getItems().setAll(currencies);

            if (!currencies.isEmpty()) {
                fromCurrencyBox.getSelectionModel().selectFirst();

                if (currencies.size() > 1) {
                    toCurrencyBox.getSelectionModel().select(1);
                }
            }

            convertButton.setDisable(currencies.isEmpty());
            messageLabel.setText("");

        } catch (Exception e) {
            e.printStackTrace();

            fromCurrencyBox.getItems().clear();
            toCurrencyBox.getItems().clear();

            convertButton.setDisable(true);

            messageLabel.setText(
                    "Database connection failed. Check the database."
            );
        }
    }

    private void convertCurrency() {
        try {
            double amount = Double.parseDouble(amountField.getText());

            String fromCurrency = fromCurrencyBox.getValue();
            String toCurrency = toCurrencyBox.getValue();

            double result = controller.convert(
                    amount,
                    fromCurrency,
                    toCurrency
            );

            controller.saveTransaction(
                    amount,
                    fromCurrency,
                    toCurrency
            );

            resultLabel.setText(
                    String.format("%.2f %s", result, toCurrency)
            );

            messageLabel.setText("Transaction saved successfully.");

        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a valid amount.");

        } catch (Exception e) {
            e.printStackTrace();

            messageLabel.setText(
                    "Conversion or transaction saving failed: "
                            + e.getMessage()
            );
        }
    }

    private void openAddCurrencyWindow(Stage owner) {
        Stage addStage = new Stage();

        addStage.setTitle("Add New Currency");
        addStage.initOwner(owner);
        addStage.initModality(Modality.APPLICATION_MODAL);

        TextField abbreviationField = new TextField();
        abbreviationField.setPromptText("Abbreviation (e.g. AED)");

        TextField nameField = new TextField();
        nameField.setPromptText("Currency name");

        TextField rateField = new TextField();
        rateField.setPromptText("Conversion rate");

        Label statusLabel = new Label();

        Button saveButton = new Button("Save Currency");

        saveButton.setOnAction(event -> {
            try {
                String abbreviation = abbreviationField.getText();
                String name = nameField.getText();

                BigDecimal rate = new BigDecimal(rateField.getText());

                controller.addCurrency(
                        abbreviation,
                        name,
                        rate
                );

                statusLabel.setText("Currency added successfully!");
                addStage.close();

            } catch (NumberFormatException e) {
                statusLabel.setText(
                        "Please enter a valid conversion rate."
                );

            } catch (Exception e) {
                e.printStackTrace();

                statusLabel.setText(
                        "Could not save currency: " + e.getMessage()
                );
            }
        });

        VBox layout = new VBox(
                12,
                abbreviationField,
                nameField,
                rateField,
                saveButton,
                statusLabel
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        addStage.setScene(new Scene(layout, 320, 280));
        addStage.showAndWait();

        loadCurrencies();
    }

    public void stop() {
        try {
            JpaUtil.close();
        } catch (Exception e) {
            System.err.println(
                    "Could not close JPA: " + e.getMessage()
            );
        }
    }
}
