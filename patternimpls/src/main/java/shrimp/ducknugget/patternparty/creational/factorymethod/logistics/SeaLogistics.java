package shrimp.ducknugget.patternparty.creational.factorymethod.logistics;

import shrimp.ducknugget.patternparty.creational.factorymethod.transportation.Ship;

/**
 * Creates {@link Ship Ships} that go on waterways!
 */
public class SeaLogistics extends Logistics<Ship> {
    @Override
    public Ship createTransport() {
        return new Ship();
    }
}
