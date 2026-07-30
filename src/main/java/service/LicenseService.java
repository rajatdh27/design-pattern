package service;
import adapter.LicenseValidatorAdapter;
import factory.LicenseFactory;
import legacy.LegacyLicenseValidator;
import logger.Logger;
import model.License;
import model.LicenseType;
import decorator.*;
import observer.*;
import validator.LicenseValidator;
import strategy.*;


public class LicenseService {

    private final Logger logger;
    private final LicenseValidator validator;
    private final LicenseNotifier notifier;

    public LicenseService() {
        this.logger = Logger.getInstance();
        this.validator = new LicenseValidatorAdapter(
                new LegacyLicenseValidator()
        );
        this.notifier =new LicenseNotifier();
        notifier.addObserver(new EmailNotificationObserver());
        notifier.addObserver(new AuditLogObserver());
    }
    public License activateLicense(LicenseType type,String licenseId){
        License license = LicenseFactory
                .createLicense(type,licenseId);
        if (validator.validate(license)) {
            license=new LoggingDecorator(license);
            ActivationStrategy activationStrategy =ActivationStrategyFactory.getStrategy(type);
            activationStrategy.activate(license);
            notifier.notifyObservers(license);
        }else {
            logger.info("License not valid");
        }
        return license;
    }
}