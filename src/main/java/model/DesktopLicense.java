package model;

public class DesktopLicense extends License {
    private static final String LICENSE_TYPE = "Desktop";
    private String ownerName;
    private String companyName;
    private String email;
    private String supportLevel;
    private boolean autoRenew;
    private DesktopLicense(Builder build) {
        super(build.licenseId, build.durationInDays);
        this.ownerName = build.ownerName;
        this.companyName = build.companyName;
        this.email = build.email;
        this.supportLevel = build.supportLevel;
        this.autoRenew = build.autoRenew;
    }
    public static Builder builder() {
        return new Builder();
    }
    public static class Builder {
        private String licenseId;
        private int durationInDays;
        private String ownerName;
        private String companyName;
        private String email;
        private String supportLevel;
        private boolean autoRenew;

        public Builder licenseId(String licenseId) {
            this.licenseId = licenseId;
            return this;
        }
        public Builder durationInDays(int durationInDays){
            this.durationInDays = durationInDays;
            return this;
        }
        public Builder ownerName(String ownerName){
            this.ownerName = ownerName;
            return this;
        }
        public Builder companyName(String companyName){
            this.companyName = companyName;
            return this;
        }
        public Builder email(String email){
            this.email = email;
            return this;
        }
        public Builder supportLevel(String supportLevel){
            this.supportLevel = supportLevel;
            return this;
        }
        public Builder autoRenew(boolean autoRenew){
            this.autoRenew = autoRenew;
            return this;
        }

        public DesktopLicense build() {

            if (licenseId == null || licenseId.isBlank()) {
                throw new IllegalArgumentException("License ID is required.");
            }

            if (durationInDays <= 0) {
                throw new IllegalArgumentException("Duration must be greater than 0.");
            }

            return new DesktopLicense(this);
        }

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
        System.out.println("Owner: "+ ownerName);
        System.out.println("Company: "+ companyName);
        System.out.println("--------------------------");
    }

    @Override
    public DesktopLicense copy() {
        return DesktopLicense.builder()
                .licenseId(this.getLicenseId())
                .durationInDays(this.getDurationInDays())
                .ownerName(this.ownerName)
                .companyName(this.companyName)
                .email(this.email)
                .supportLevel(this.supportLevel)
                .autoRenew(this.autoRenew)
                .build();
    }
}
