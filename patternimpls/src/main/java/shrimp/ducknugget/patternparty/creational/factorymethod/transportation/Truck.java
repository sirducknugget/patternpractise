package shrimp.ducknugget.patternparty.creational.factorymethod.transportation;

/**
 * Vehicle that transports goods over roads
 */
public class Truck implements Transport {
    @Override
    public void deliver() {
        System.out.println("Truck goes to the plant like 'WROOOOM!'");
    }
}
