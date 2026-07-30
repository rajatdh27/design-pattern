package observer;

import model.License;
import logger.Logger;

public class EmailNotificationObserver implements LicenseObserver {
    private final Logger logger=Logger.getInstance();
    @Override
    public void update(License license) {
        logger.info("Sending email notification for license: "
                + license.getLicenseId());
    }
}
