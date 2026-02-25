package com.example.firebasepage;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();
        webView.getEngine().setJavaScriptEnabled(true);

        // --- NEW CODE: This catches JavaScript alert() and makes it visible ---
        webView.getEngine().setOnAlert(event -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("System Notification");
            alert.setHeaderText(null);
            alert.setContentText(event.getData());
            alert.showAndWait();
        });
        // ----------------------------------------------------------------------

        URL url = getClass().getResource("dashboard.html");
        if (url != null) {
            webView.getEngine().load(url.toExternalForm());
        } else {
            System.err.println("Error: Could not find dashboard.html");
        }

        Scene scene = new Scene(webView);
        stage.setTitle("Healthcare App Portal");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}