package service;
import adapter.LicenseValidatorAdapter;
import chain.ActivationHandler;
import chain.NotificationHandler;
import chain.ValidationHandler;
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
    private LicenseNotifier notifier;

    public LicenseService() {
        this.logger = Logger.getInstance();
        this.validator = new LicenseValidatorAdapter(
                new LegacyLicenseValidator()
        );
    }
    public License activateLicense(LicenseType type,String licenseId){
        License license = LicenseFactory
                .createLicense(type,licenseId);
        notifier =new LicenseNotifier();
        notifier.addObserver(new EmailNotificationObserver());
        notifier.addObserver(new AuditLogObserver());
        ActivationStrategy activationStrategy =ActivationStrategyFactory.getStrategy(type);
        ValidationHandler validationHandler = new ValidationHandler();
        ActivationHandler activationHandler = new ActivationHandler(activationStrategy);
        NotificationHandler notificationHandler = new NotificationHandler(notifier);

        validationHandler.setNext(activationHandler);
        activationHandler.setNext(notificationHandler);

        validationHandler.handle(license);

        return license;
    }
}