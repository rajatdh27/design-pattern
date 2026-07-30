package strategy;
import model.License;
import logger.Logger;

public class DesktopActivationStrategy implements ActivationStrategy{
    private final Logger logger = Logger.getInstance();
    @Override
    public void activate(License license) {
        logger.info("Applying Desktop Activation Strategy...");
        license.activate();
    }
}
