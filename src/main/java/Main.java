import logger.Logger;

public class Main {
    public static void main(String[] arg){
        Logger logger = Logger.getInstance();

        logger.info("Application Started");
        logger.debug("Configuration Loading");
        logger.warn("License Expiry in 7 days");
        logger.error("Unable to connect to DB");
    }
}
