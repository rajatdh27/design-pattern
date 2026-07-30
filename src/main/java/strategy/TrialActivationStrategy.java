package strategy;
import model.License;
import logger.Logger;

public class TrialActivationStrategy implements ActivationStrategy{
    private final Logger logger = Logger.getInstance();
    @Override
    public void activate(License license) {
        logger.info("Applying Trial Activation Strategy...");
        license.activate();
    }
}
