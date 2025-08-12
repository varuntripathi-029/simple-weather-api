package com.weather.service;

import com.weather.model.WeatherResponse;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();
    private final String[] conditions = {"sunny", "cloudy", "rainy", "partly-cloudy", "stormy"};
    private final String[] descriptions = {
            "Clear sunny skies", "Overcast clouds", "Light rain showers",
            "Partly cloudy", "Thunderstorms expected"
    };

    public WeatherResponse getCurrentWeather(String city) {
        System.out.println("🔄 Processing current weather request for: " + city);

        WeatherResponse response = new WeatherResponse();
        response.setCity(city);
        response.setCountry("IN");
        response.setTimestamp(LocalDateTime.now());
        response.setSuccess(true);
        response.setMessage("Current weather data retrieved successfully");

        // Generate current weather data
        response.setCurrent(generateWeatherData(0));

        System.out.println("✅ Current weather data generated for: " + city);
        return response;
    }

    public WeatherResponse getWeatherForecast(String city) {
        System.out.println("🔄 Processing forecast request for: " + city);

        WeatherResponse response = new WeatherResponse();
        response.setCity(city);
        response.setCountry("IN");
        response.setTimestamp(LocalDateTime.now());
        response.setSuccess(true);
        response.setMessage("5-day weather forecast retrieved successfully");

        // Generate 5-day forecast
        List<WeatherResponse.WeatherData> forecast = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            forecast.add(generateWeatherData(i));
        }
        response.setForecast(forecast);

        System.out.println("✅ Forecast data generated for: " + city);
        return response;
    }

    private WeatherResponse.WeatherData generateWeatherData(int dayOffset) {
        WeatherResponse.WeatherData data = new WeatherResponse.WeatherData();

        data.setDate(LocalDateTime.now().plusDays(dayOffset));
        data.setCondition(conditions[random.nextInt(conditions.length)]);
        data.setDescription(descriptions[random.nextInt(descriptions.length)]);

        // Generate temperature data
        int baseTemp = 20 + random.nextInt(15); // 20-35°C
        data.setTemperature(baseTemp);
        data.setFeelsLike(baseTemp + random.nextInt(5) - 2);
        data.setMinTemp(baseTemp - random.nextInt(5));
        data.setMaxTemp(baseTemp + random.nextInt(8));
        data.setTempUnit("°C");

        // Generate other weather parameters
        data.setHumidity(30 + random.nextInt(50)); // 30-80%
        data.setPressure(1000 + random.nextInt(50)); // 1000-1050 hPa
        data.setWindSpeed(random.nextInt(25)); // 0-25 km/h
        data.setWindDirection(getRandomWindDirection());
        data.setVisibility(5 + random.nextInt(15)); // 5-20 km
        data.setUvIndex(random.nextInt(11)); // 0-10

        return data;
    }

    private String getRandomWindDirection() {
        String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        return directions[random.nextInt(directions.length)];
    }
}