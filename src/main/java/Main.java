import adapter.LicenseValidatorAdapter;
import legacy.LegacyLicenseValidator;
import logger.Logger;
import factory.LicenseFactory;
import decorator.*;
import model.*;
import validator.LicenseValidator;

public class Main {
    public static void main(String[] args){
        Logger logger = Logger.getInstance();

        logger.info("Application Started");
        logger.debug("Configuration Loading");
        logger.info("License Creation Started");

        License trial = LicenseFactory
                .createLicense(LicenseType.TRIAL,"TRIAL123");
        License desktop = LicenseFactory
                .createLicense(LicenseType.DESKTOP,"DES123");
        License server = LicenseFactory
                .createLicense(LicenseType.SERVER,"SERV123");
        DesktopLicense desktopTwo = (DesktopLicense)desktop.copy();
        //desktopTwo.displayDetails();
        desktop = new LoggingDecorator(desktop);
        desktop.activate();
        trial.activate();
        server.activate();

        server.displayDetails();
        trial.displayDetails();

        LicenseValidator validator =
                new LicenseValidatorAdapter(new LegacyLicenseValidator());

        if (validator.validate(desktop)) {
            desktop.activate();
        }

        logger.warn("License Expiry in 7 days");
        logger.error("Unable to connect to DB");

    }
}
