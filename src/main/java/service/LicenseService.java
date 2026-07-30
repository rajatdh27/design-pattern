package service;
import adapter.LicenseValidatorAdapter;
import factory.LicenseFactory;
import legacy.LegacyLicenseValidator;
import logger.Logger;
import model.License;
import model.LicenseType;
import decorator.*;
import validator.LicenseValidator;

public class LicenseService {

    private final Logger logger;
    private final LicenseValidator validator;

    public LicenseService() {
        this.logger = Logger.getInstance();
        this.validator = new LicenseValidatorAdapter(
                new LegacyLicenseValidator()
        );
    }
    public License activateLicense(LicenseType type,String licenseId){
        License license = LicenseFactory
                .createLicense(type,licenseId);
        if (validator.validate(license)) {
            license=new LoggingDecorator(license);
            license.activate();
        }else {
            logger.info("License not valid");
        }
        return license;
    }
}