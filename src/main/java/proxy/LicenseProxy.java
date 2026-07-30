package proxy;

import model.License;

public class LicenseProxy extends License {

    private final License license;

    public LicenseProxy(License license) {
        super(license.getLicenseId(), license.getDurationInDays());
        this.license = license;
    }

    @Override
    public void activate() {
        license.activate();
    }

    @Override
    public void displayDetails() {
        if (license.isActive()) {
            license.displayDetails();
        } else {
            System.out.println("Access denied. License is not activated.");
        }
    }
}