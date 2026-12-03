
package com.example.currencyconverter;

import com.example.currencyconverter.view.PetView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage stage) {
        PetView view = new PetView();
        view.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}