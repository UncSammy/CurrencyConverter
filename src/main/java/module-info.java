
module com.example.currencyconverter {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.currencyconverter;
    opens com.example.currencyconverter to javafx.fxml;
}
