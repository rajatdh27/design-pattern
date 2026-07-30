import adapter.LicenseValidatorAdapter;
import legacy.LegacyLicenseValidator;
import logger.Logger;
import factory.LicenseFactory;
import decorator.*;
import model.*;
import validator.LicenseValidator;
import service.LicenseService;
import proxy.*;

public class Main {
    public static void main(String[] args){
        Logger logger = Logger.getInstance();

        logger.info("Application Started");
        logger.debug("Configuration Loading");
        logger.info("License Creation Started");

        LicenseService licenseService=new LicenseService();
        License trial=licenseService.activateLicense(LicenseType.TRIAL,"TRIAL123");
        License desktop =licenseService.activateLicense(LicenseType.DESKTOP,"DES123");
        License server =licenseService.activateLicense(LicenseType.SERVER,"SERV123");

        logger.info("License Creation Completed");

        logger.warn("License Expiry in 7 days");
        logger.error("Unable to connect to DB");

    }
}
