package chain;

import adapter.LicenseValidatorAdapter;
import legacy.LegacyLicenseValidator;
import model.License;
import model.LicenseType;
import strategy.ActivationStrategy;
import strategy.ActivationStrategyFactory;
import validator.LicenseValidator;

public class ActivationHandler extends Handler {

    private final ActivationStrategy activationStrategy;

    public ActivationHandler(ActivationStrategy activationStrategy) {
        this.activationStrategy = activationStrategy;
    }

    @Override
    public void handle(License license) {
        activationStrategy.activate(license);
        if (nextHandler != null) {
            nextHandler.handle(license);
        }
    }
}
