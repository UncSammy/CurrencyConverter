package com.example.currencyconverter;

import com.example.currencyconverter.view.CurrencyConverterView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {

    private CurrencyConverterView view;

    @Override
    public void start(Stage primaryStage) {
        view = new CurrencyConverterView();
        view.start(primaryStage);
    }

    @Override
    public void stop() {
        if (view != null) {
            view.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}