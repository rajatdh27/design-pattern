package strategy;

import model.LicenseType;

public class ActivationStrategyFactory {
    public static ActivationStrategy getStrategy(LicenseType type) {
        return switch (type){
            case TRIAL -> new TrialActivationStrategy();
            case DESKTOP -> new DesktopActivationStrategy();
            case SERVER -> new ServerActivationStrategy();
        };
    }
}
