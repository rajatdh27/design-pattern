package chain;

import model.License;
import observer.LicenseNotifier;

public class NotificationHandler extends Handler {

    private final LicenseNotifier notifier;

    public NotificationHandler(LicenseNotifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void handle(License license) {

        notifier.notifyObservers(license);

        if (nextHandler != null) {
            nextHandler.handle(license);
        }
    }
}