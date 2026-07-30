import logger.Logger;
import factory.LicenseFactory;
import decorator.*;
import model.*;

public class Main {
    public static void main(String[] args){
        Logger logger = Logger.getInstance();

        logger.info("Application Started");
        logger.debug("Configuration Loading");
        logger.info("License Creation Started");

        License trial = LicenseFactory
                .createLicense(LicenseType.TRIAL,"TRIAL123");
        License desktop = LicenseFactory
                .createLicense(LicenseType.DESKTOP,"DESK123");
        License server = LicenseFactory
                .createLicense(LicenseType.SERVER,"SERV123");

        desktop = new LoggingDecorator(desktop);
        desktop.activate();
        trial.activate();
        server.activate();

        server.displayDetails();
        trial.displayDetails();

        DesktopLicense desktopTwo = (DesktopLicense)desktop.copy();
        //desktopTwo.displayDetails();

        logger.warn("License Expiry in 7 days");
        logger.error("Unable to connect to DB");

    }
}
