package adapter;
import legacy.LegacyLicenseValidator;
import model.License;
import validator.LicenseValidator;
import logger.Logger;

public class LicenseValidatorAdapter implements LicenseValidator {
    private final LegacyLicenseValidator legacyValidator;
    private final Logger logger=Logger.getInstance();

    public LicenseValidatorAdapter(LegacyLicenseValidator legacyValidator) {
        this.legacyValidator = legacyValidator;
    }

    @Override
    public boolean validate(License license) {
        int result = legacyValidator.check(license.getLicenseId());
        logger.info("Validating License");
        if(result==1){
            logger.info("License is valid");
            return true;
        }else{
            logger.info("License is not valid");
            return false;
        }
    }
}