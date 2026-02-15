package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Hop in, we're going to the main station.
 */
public class BusFrame implements Frame {
    @Override
    public int wheelCount() {
        return 6;
    }
}
