package com.weather;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class WeatherAppGUI extends Application {
    private TextField locationInput;
    private TextArea weatherDisplayArea;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Weather Information App");

        Label locationLabel = new Label("Enter City:");
        locationInput = new TextField();
        Button searchButton = new Button("Search");
        searchButton.setOnAction((final ActionEvent e) -> extracted());

        weatherDisplayArea = new TextArea();
        weatherDisplayArea.setEditable(false);

        VBox root = new VBox(10);
        root.getChildren().addAll(locationLabel, locationInput, searchButton, weatherDisplayArea);
        root.setPrefSize(400, 300);

        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    private void extracted() {
        searchWeather();
    }

    private void searchWeather() {
        String city = locationInput.getText();
        if (!city.isEmpty()) {
            WeatherAPI weatherAPI = new WeatherAPI();
            String weatherInfo = weatherAPI.getWeatherInfo(city);
            if (weatherInfo != null) {
                weatherDisplayArea.setText(weatherInfo);
            } else {
                weatherDisplayArea.setText("Failed to fetch weather data.");
            }
        } else {
            weatherDisplayArea.setText("Please enter a city.");
        }
    }
}
