package com.weather.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class WeatherResponse {
    private String city;
    private String country;
    private LocalDateTime timestamp;
    private boolean success;
    private String message;
    private WeatherData current;
    private List<WeatherData> forecast;

    // Constructors
    public WeatherResponse() {}

    // Getters and Setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public WeatherData getCurrent() { return current; }
    public void setCurrent(WeatherData current) { this.current = current; }

    public List<WeatherData> getForecast() { return forecast; }
    public void setForecast(List<WeatherData> forecast) { this.forecast = forecast; }

    // Inner class for Weather Data
    public static class WeatherData {
        private LocalDateTime date;
        private String condition;
        private String description;
        private int temperature;
        private int feelsLike;
        private int minTemp;
        private int maxTemp;
        private String tempUnit;
        private int humidity;
        private int pressure;
        private int windSpeed;
        private String windDirection;
        private int visibility;
        private int uvIndex;

        // Constructors
        public WeatherData() {}

        // Getters and Setters
        public LocalDateTime getDate() { return date; }
        public void setDate(LocalDateTime date) { this.date = date; }

        public String getCondition() { return condition; }
        public void setCondition(String condition) { this.condition = condition; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public int getTemperature() { return temperature; }
        public void setTemperature(int temperature) { this.temperature = temperature; }

        public int getFeelsLike() { return feelsLike; }
        public void setFeelsLike(int feelsLike) { this.feelsLike = feelsLike; }

        public int getMinTemp() { return minTemp; }
        public void setMinTemp(int minTemp) { this.minTemp = minTemp; }

        public int getMaxTemp() { return maxTemp; }
        public void setMaxTemp(int maxTemp) { this.maxTemp = maxTemp; }

        public String getTempUnit() { return tempUnit; }
        public void setTempUnit(String tempUnit) { this.tempUnit = tempUnit; }

        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }

        public int getPressure() { return pressure; }
        public void setPressure(int pressure) { this.pressure = pressure; }

        public int getWindSpeed() { return windSpeed; }
        public void setWindSpeed(int windSpeed) { this.windSpeed = windSpeed; }

        public String getWindDirection() { return windDirection; }
        public void setWindDirection(String windDirection) { this.windDirection = windDirection; }

        public int getVisibility() { return visibility; }
        public void setVisibility(int visibility) { this.visibility = visibility; }

        public int getUvIndex() { return uvIndex; }
        public void setUvIndex(int uvIndex) { this.uvIndex = uvIndex; }
    }
}