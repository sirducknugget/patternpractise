package shrimp.ducknugget.factorymethod.logistics;

import shrimp.ducknugget.factorymethod.transportation.Transport;

/**
 * Abstraction of a delivery route.
 *
 * @param <T> Type of Transport to use for delivery
 */
public abstract class Logistics<T extends Transport> {

    /**
     * Create a transportation vessel!
     *
     * @return the created vehicle
     */
    public abstract T createTransport();
}
