
package com.example.currencyconverter;

import com.example.currencyconverter.datasource.DatabaseConnection;
import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        if (DatabaseConnection.testConnection()) {
            System.out.println("Database connection successful!");
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText("Connection failed");
            alert.setContentText(
                    "Could not connect to the currency_converter database. " +
                            "Check MariaDB service and appuser credentials."
            );
            alert.showAndWait();
        }

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("hello-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
