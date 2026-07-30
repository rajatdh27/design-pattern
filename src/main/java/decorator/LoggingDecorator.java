package decorator;

import model.License;

public class LoggingDecorator extends LicenseDecorator{
    public LoggingDecorator(License license) {
        super(license);
    }
    @Override
    public void activate() {
        LOGGER.info("Activating license: " + license.getLicenseId());
        super.activate();
        LOGGER.info("Activation completed: " + license.getLicenseId());
    }

    @Override
    public void displayDetails(){
        LOGGER.info("Displaying Details");
        super.displayDetails();
        LOGGER.info("Details displayed");
    }
}
