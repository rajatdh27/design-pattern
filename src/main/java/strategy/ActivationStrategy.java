package strategy;

import model.License;

public interface ActivationStrategy {

    void activate(License license);
}