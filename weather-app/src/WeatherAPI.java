package com.weather;

import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherAPI {
    private static final String API_KEY = "bfd9d13450803a1025f0dc04fecd2d28";
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";

    public String getWeatherInfo(String city) {
        try {
            String urlString = BASE_URL + "?q=" + city + "&appid=" + API_KEY;
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject jsonObject = new JSONObject(response.toString());
            // Extract weather information from jsonObject and return as a string
            return "Temperature: " + jsonObject.getJSONObject("main").getDouble("temp") + "°C\n" +
                   "Humidity: " + jsonObject.getJSONObject("main").getDouble("humidity") + "%\n" +
                   "Wind Speed: " + jsonObject.getJSONObject("wind").getDouble("speed") + "m/s\n" +
                   "Conditions: " + jsonObject.getJSONArray("weather").getJSONObject(0).getString("description");
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
