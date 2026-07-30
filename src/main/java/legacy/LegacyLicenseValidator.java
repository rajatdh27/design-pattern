package legacy;

public class LegacyLicenseValidator {
    public int check(String licenseId) {
        if (licenseId == null || licenseId.isBlank()) {
            return 0;
        }

        if (licenseId.startsWith("DESK")
                || licenseId.startsWith("SERV")
                || licenseId.startsWith("TRIAL")) {
            return 1;
        }

        return 0;
    }
}
