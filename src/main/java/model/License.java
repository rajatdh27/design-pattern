package model;

public abstract class License {
    private String licenseId;
    private int durationInDays;
    private boolean isActive;

    public License(String licenseId, int durationInDays) {
        this.licenseId = licenseId;
        this.durationInDays = durationInDays;
        this.isActive= false;
    }

    public abstract void activate();
    public abstract void displayDetails();

    public String getLicenseId() {
        return licenseId;
    }

    public int getDurationInDays() {
        return durationInDays;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
    public License copy() {
        // default implementation
        return null;
    }
}
