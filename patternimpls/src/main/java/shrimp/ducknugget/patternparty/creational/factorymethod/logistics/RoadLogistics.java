package shrimp.ducknugget.patternparty.creational.factorymethod.logistics;

import shrimp.ducknugget.patternparty.creational.factorymethod.transportation.Truck;

/**
 * Creates {@link Truck Trucks} that go on roads!
 */
public class RoadLogistics extends Logistics<Truck> {

    @Override
    public Truck createTransport() {
        return new Truck();
    }
}
