package shrimp.ducknugget.patternparty.creational.factorymethod.transportation;

/**
 * Vehicle that transports goods over waterways
 */
public class Ship implements Transport {
    @Override
    public void deliver() {
        System.out.println("Ship goes to the plant like 'blub blub blub'");
    }
}
