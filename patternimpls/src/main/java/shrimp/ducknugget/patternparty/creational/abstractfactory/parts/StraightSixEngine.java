package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Straight six 3.0L. Nice.
 */
public class StraightSixEngine implements Engine {
    @Override
    public int cylinders() {
        return 6;
    }

    @Override
    public int displacement() {
        return 3000;
    }
}
