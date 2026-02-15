package shrimp.ducknugget.creational.factorymethod;

import shrimp.ducknugget.creational.factorymethod.logistics.RoadLogistics;
import shrimp.ducknugget.creational.factorymethod.logistics.SeaLogistics;
import shrimp.ducknugget.creational.factorymethod.transportation.Transport;

/**
 * Demo application of the factory method pattern
 */
public class LogisticsHub {

    public static void main(String[] args) {
        final Transport roadTransport = new RoadLogistics().createTransport();
        final Transport seaTransport = new SeaLogistics().createTransport();

        roadTransport.deliver();
        seaTransport.deliver();
    }
}
