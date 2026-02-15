package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * 2 wheels, must be a Bike, duh.
 */
public class BikeFrame implements Frame {
    @Override
    public int wheelCount() {
        return 2;
    }
}
