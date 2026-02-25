module com.example.firebasepage {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    opens com.example.firebasepage to javafx.fxml;
    exports com.example.firebasepage;
}