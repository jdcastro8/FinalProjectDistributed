package org.example.alert;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AlertEngine {

    public interface AlertStrategy {

        boolean matches(WeatherData weather);

        String getMessage();
    }

    public static class HeatStrategy implements AlertStrategy {

        @Override
        public boolean matches(WeatherData weather) {

            return weather.temperature() >= 35;
        }

        @Override
        public String getMessage() {

            return "Extreme heat alert";
        }
    }

    public static class ColdStrategy implements AlertStrategy {

        @Override
        public boolean matches(WeatherData weather) {

            return weather.temperature() <= 0;
        }

        @Override
        public String getMessage() {

            return "Freezing temperature alert";
        }
    }

    public static class WindStrategy implements AlertStrategy {

        @Override
        public boolean matches(WeatherData weather) {

            return weather.windSpeed() >= 50;
        }

        @Override
        public String getMessage() {

            return "High wind alert";
        }
    }

    public static class StormStrategy implements AlertStrategy {

        @Override
        public boolean matches(WeatherData weather) {

            return weather.weatherCode() == 95
                    || weather.weatherCode() == 96
                    || weather.weatherCode() == 99;
        }

        @Override
        public String getMessage() {

            return "Thunderstorm alert";
        }
    }

    public abstract static class AlertHandler {

        private AlertHandler next;

        public AlertHandler setNext(AlertHandler next) {

            this.next = next;
            return next;
        }

        public final void handle(
                WeatherData weather,
                List<String> alerts) {

            if (shouldAlert(weather)) {

                alerts.add(createMessage());
            }

            if (next != null) {

                next.handle(weather, alerts);
            }
        }

        protected abstract boolean shouldAlert(
                WeatherData weather);

        protected abstract String createMessage();
    }

    public static class StrategyHandler extends AlertHandler {

        private final AlertStrategy strategy;

        public StrategyHandler(AlertStrategy strategy) {

            this.strategy = strategy;
        }

        @Override
        protected boolean shouldAlert(WeatherData weather) {

            return strategy.matches(weather);
        }

        @Override
        protected String createMessage() {

            return strategy.getMessage();
        }
    }

    private final AlertHandler firstHandler;

    public AlertEngine() {

        firstHandler = new StrategyHandler(new HeatStrategy());

        firstHandler
                .setNext(new StrategyHandler(new ColdStrategy()))
                .setNext(new StrategyHandler(new WindStrategy()))
                .setNext(new StrategyHandler(new StormStrategy()));
    }

    public List<String> evaluate(WeatherData weather) {

        List<String> alerts = new ArrayList<>();

        firstHandler.handle(weather, alerts);

        return alerts;
    }
}