module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires jackson.annotations;
    requires static lombok;
    requires jackson.databind;
    requires jackson.core;

    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
}