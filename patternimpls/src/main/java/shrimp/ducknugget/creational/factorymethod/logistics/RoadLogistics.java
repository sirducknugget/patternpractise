package shrimp.ducknugget.creational.factorymethod.logistics;

import shrimp.ducknugget.creational.factorymethod.transportation.Truck;

/**
 * Creates {@link Truck Trucks} that go on roads!
 */
public class RoadLogistics extends Logistics<Truck> {

    @Override
    public Truck createTransport() {
        return new Truck();
    }
}
