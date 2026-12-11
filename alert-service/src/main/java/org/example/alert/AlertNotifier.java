package org.example.alert;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AlertNotifier {

    public interface AlertObserver {

        void update(String message);
    }

    public static class ConsoleObserver implements AlertObserver {

        @Override
        public void update(String message) {

            System.out.println("ALERT: " + message);
        }
    }

    private final List<AlertObserver> observers =
            new ArrayList<>();

    public AlertNotifier() {

        addObserver(new ConsoleObserver());
    }

    public void addObserver(AlertObserver observer) {

        if (!observers.contains(observer)) {

            observers.add(observer);
        }
    }

    public void removeObserver(AlertObserver observer) {

        observers.remove(observer);
    }

    public void notifyObservers(String message) {

        for (AlertObserver observer : List.copyOf(observers)) {

            observer.update(message);
        }
    }
}