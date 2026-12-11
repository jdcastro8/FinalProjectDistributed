package org.example.weather;

public class WeatherEvent {

    private final double latitude;
    private final double longitude;
    private final double temperature;
    private final double windSpeed;
    private final int weatherCode;

    private WeatherEvent(Builder builder) {

        this.latitude = builder.latitude;
        this.longitude = builder.longitude;
        this.temperature = builder.temperature;
        this.windSpeed = builder.windSpeed;
        this.weatherCode = builder.weatherCode;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public int getWeatherCode() {
        return weatherCode;
    }

    public static class Builder {

        private double latitude;
        private double longitude;
        private double temperature;
        private double windSpeed;
        private int weatherCode;

        public Builder latitude(double latitude) {

            this.latitude = latitude;
            return this;
        }

        public Builder longitude(double longitude) {

            this.longitude = longitude;
            return this;
        }

        public Builder temperature(double temperature) {

            this.temperature = temperature;
            return this;
        }

        public Builder windSpeed(double windSpeed) {

            this.windSpeed = windSpeed;
            return this;
        }

        public Builder weatherCode(int weatherCode) {

            this.weatherCode = weatherCode;
            return this;
        }

        public WeatherEvent build() {

            return new WeatherEvent(this);
        }
    }
}