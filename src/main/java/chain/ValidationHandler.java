package chain;

import adapter.*;
import legacy.LegacyLicenseValidator;
import model.License;
import validator.LicenseValidator;

public class ValidationHandler extends Handler{
    private final LicenseValidator validator= new LicenseValidatorAdapter(new LegacyLicenseValidator());
    @Override
    public void handle(License license) {
        if (!validator.validate(license)) {
            return;
        }

        if (nextHandler != null) {
            nextHandler.handle(license);
        }
    }
}
