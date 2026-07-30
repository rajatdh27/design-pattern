package observer;

import model.License;

import java.util.ArrayList;
import java.util.List;

public class LicenseNotifier {
    private final List<LicenseObserver> observers = new ArrayList<>();

    public void addObserver(LicenseObserver observer) {
        observers.add(observer);
    }
    public void removeObserver(LicenseObserver observer) {
        observers.remove(observer);
    }
    public void notifyObservers(License license) {
        for(LicenseObserver ob: observers){
            ob.update(license);
        }
    }
}
