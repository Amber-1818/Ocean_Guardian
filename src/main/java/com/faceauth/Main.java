package com.faceauth;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class Main extends Application {
    @Override
    public void start(Stage stage) {

        Label heading = new Label("🌊 Ocean Guardian Dashboard");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label chlorophyllData = new Label("Fetching data...");

        // WebView for Map
        WebView mapView = new WebView();
        WebEngine engine = mapView.getEngine();
        engine.loadContent("""
<html>
<head>
<link rel="stylesheet" href="https://unpkg.com/leaflet/dist/leaflet.css"/>
<script src="https://unpkg.com/leaflet/dist/leaflet.js"></script>
</head>
<body>
<div id="map" style="height:300px;"></div>
<script>
 var map = L.map('map').setView([12, 72], 5);
 L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png').addTo(map);
 L.marker([12, 72]).addTo(map).bindPopup("Sample HAB Risk Zone");
</script>
</body>
</html>
""");

        VBox root = new VBox(15, heading, chlorophyllData, mapView);
        root.setStyle("-fx-padding: 20px;");

        // Background thread se data fetch karo
        new Thread(() -> {
            try {
                String json = OceanDataFetcher.fetchChlorophyll();
                javafx.application.Platform.runLater(() -> chlorophyllData.setText("Chlorophyll Data: " + json));
            } catch (Exception e) {
                javafx.application.Platform.runLater(() -> chlorophyllData.setText("Error fetching data"));
            }
        }).start();

        Scene scene = new Scene(root, 600, 500);
        stage.setScene(scene);
        stage.setTitle("Ocean Guardian");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
