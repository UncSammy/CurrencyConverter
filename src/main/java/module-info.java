
module com.example.currencyconverter {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.currencyconverter to javafx.fxml;

    exports com.example.currencyconverter;
    exports com.example.currencyconverter.controller;
    opens com.example.currencyconverter.controller to javafx.fxml;
    exports com.example.currencyconverter.view;
    opens com.example.currencyconverter.view to javafx.fxml;
    exports com.example.currencyconverter.entity;
    opens com.example.currencyconverter.entity to javafx.fxml;
    exports com.example.currencyconverter.datasource;
    opens com.example.currencyconverter.datasource to javafx.fxml;
}
