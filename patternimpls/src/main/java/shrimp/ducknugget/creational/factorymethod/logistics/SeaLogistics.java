package shrimp.ducknugget.creational.factorymethod.logistics;

import shrimp.ducknugget.creational.factorymethod.transportation.Ship;

/**
 * Creates {@link Ship Ships} that go on waterways!
 */
public class SeaLogistics extends Logistics<Ship> {
    @Override
    public Ship createTransport() {
        return new Ship();
    }
}
