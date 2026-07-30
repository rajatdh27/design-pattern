package decorator;

import model.*;
import logger.*;

public abstract class LicenseDecorator extends License{

    protected final License license;
    protected static final Logger LOGGER = Logger.getInstance();
    public LicenseDecorator(License license) {
        super(license.getLicenseId(), license.getDurationInDays());
        this.license=license;
    }
    @Override
    public void activate() {
        license.activate();
    }
    @Override
    public void displayDetails() {
        license.displayDetails();
    }
}
