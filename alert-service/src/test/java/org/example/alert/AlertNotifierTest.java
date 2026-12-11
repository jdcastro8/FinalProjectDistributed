package org.example.alert;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class AlertNotifierTest {

    @Test
    void testObserverReceivesAlert() {

        AlertNotifier notifier = new AlertNotifier();

        AlertNotifier.AlertObserver observer =
                mock(AlertNotifier.AlertObserver.class);

        notifier.addObserver(observer);

        notifier.notifyObservers("High wind alert");

        verify(observer).update("High wind alert");
    }

    @Test
    void testMultipleObservers() {

        AlertNotifier notifier = new AlertNotifier();

        AlertNotifier.AlertObserver first =
                mock(AlertNotifier.AlertObserver.class);

        AlertNotifier.AlertObserver second =
                mock(AlertNotifier.AlertObserver.class);

        notifier.addObserver(first);
        notifier.addObserver(second);

        notifier.notifyObservers("Thunderstorm alert");

        verify(first).update("Thunderstorm alert");
        verify(second).update("Thunderstorm alert");
    }

    @Test
    void testRemovedObserver() {

        AlertNotifier notifier = new AlertNotifier();

        AlertNotifier.AlertObserver observer =
                mock(AlertNotifier.AlertObserver.class);

        notifier.addObserver(observer);
        notifier.removeObserver(observer);

        notifier.notifyObservers("Extreme heat alert");

        verifyNoInteractions(observer);
    }

    @Test
    void testDuplicateObserverRegistration() {

        AlertNotifier notifier = new AlertNotifier();

        AlertNotifier.AlertObserver observer =
                mock(AlertNotifier.AlertObserver.class);

        notifier.addObserver(observer);
        notifier.addObserver(observer);

        notifier.notifyObservers("High wind alert");

        verify(observer, times(1))
                .update("High wind alert");
    }
}