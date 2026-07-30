package strategy;
import model.License;
import logger.Logger;

public class ServerActivationStrategy implements ActivationStrategy{
    private final Logger logger = Logger.getInstance();
    @Override
    public void activate(License license) {
        logger.info("Applying Server Activation Strategy...");
        license.activate();
    }
}