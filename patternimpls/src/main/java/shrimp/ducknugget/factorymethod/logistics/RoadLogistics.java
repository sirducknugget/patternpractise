package shrimp.ducknugget.factorymethod.logistics;

import shrimp.ducknugget.factorymethod.transportation.Truck;

/**
 * Creates {@link Truck Trucks} that go on roads!
 */
public class RoadLogistics extends Logistics<Truck> {

    @Override
    public Truck createTransport() {
        return new Truck();
    }
}
