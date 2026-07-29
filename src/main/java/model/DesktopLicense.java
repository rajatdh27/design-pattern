package model;

public class DesktopLicense extends License {
    private static final String LICENSE_TYPE = "Desktop";
    public DesktopLicense(String licenseId) {
        super(licenseId, 365);
    }

    @Override
    public void activate() {
        setActive(true);
    }

    @Override
    public void displayDetails() {
        System.out.println("--------------------------");
        System.out.println("License ID: "+ this.getLicenseId());
        System.out.println("License Type: "+LICENSE_TYPE);
        System.out.println("Duration: "+ this.getDurationInDays()+" days");
        System.out.println("Status: "+ (isActive()?"Active":"Inactive"));
        System.out.println("--------------------------");
    }
}
