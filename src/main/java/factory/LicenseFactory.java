package factory;

import model.*;

public final class LicenseFactory {
    private LicenseFactory() {
        // Prevent instantiation
    }
    // Factory method to create licenses based on type
    public static License createLicense(LicenseType type, String licenseId) {
        return switch (type) {
            case DESKTOP -> DesktopLicense.builder()
                    .licenseId(licenseId)
                    .durationInDays(365)
                    .ownerName("Default Owner")
                    .companyName("Default Company")
                    .email("default@example.com")
                    .supportLevel("Standard")
                    .autoRenew(false)
                    .build();
            case SERVER -> new ServerLicense(licenseId);
            case TRIAL -> new TrialLicense(licenseId);
            default -> throw new IllegalArgumentException("Unknown license type: " + type);
        };
    }

}
