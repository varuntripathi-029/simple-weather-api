package com.weather.controller;

import com.weather.model.WeatherResponse;
import com.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    // Health check endpoint
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Weather API is healthy! 🌤️");
    }

    // Get current weather by city name in path
    @GetMapping("/current/{city}")
    public ResponseEntity<WeatherResponse> getCurrentWeather(@PathVariable String city) {
        System.out.println("📍 Getting current weather for: " + city);
        WeatherResponse weather = weatherService.getCurrentWeather(city);
        return ResponseEntity.ok(weather);
    }

    // Get current weather by query parameter
    @GetMapping("/current")
    public ResponseEntity<WeatherResponse> getCurrentWeatherByQuery(@RequestParam String city) {
        System.out.println("📍 Getting current weather for: " + city + " (via query param)");
        WeatherResponse weather = weatherService.getCurrentWeather(city);
        return ResponseEntity.ok(weather);
    }

    // Get weather forecast
    @GetMapping("/forecast/{city}")
    public ResponseEntity<WeatherResponse> getWeatherForecast(@PathVariable String city) {
        System.out.println("📊 Getting weather forecast for: " + city);
        WeatherResponse weather = weatherService.getWeatherForecast(city);
        return ResponseEntity.ok(weather);
    }
}