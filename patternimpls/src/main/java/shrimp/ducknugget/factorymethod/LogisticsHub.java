package shrimp.ducknugget.factorymethod;

import shrimp.ducknugget.factorymethod.logistics.RoadLogistics;
import shrimp.ducknugget.factorymethod.logistics.SeaLogistics;
import shrimp.ducknugget.factorymethod.transportation.Transport;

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
