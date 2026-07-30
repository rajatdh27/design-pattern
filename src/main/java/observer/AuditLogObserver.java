package observer;

import model.License;
import logger.Logger;


public class AuditLogObserver implements LicenseObserver {
    private final logger.Logger logger = Logger.getInstance();
    @Override
    public void update(License license) {
        logger.info("AUDIT: License " + license.getLicenseId() + " was updated. Current status: " + (license.isActive() ? "Active" : "Inactive"));
    }
}
