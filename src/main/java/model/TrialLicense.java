package model;

public class TrialLicense extends License {
    private static final String LICENSE_TYPE = "Trial";
    public TrialLicense(String licenseId) {
        super(licenseId, 30);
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
