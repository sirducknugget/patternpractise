package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Flat 6 - one of the best sounding pieces of engineering
 */
public class BoxerEngine implements Engine {
    @Override
    public int cylinders() {
        return 6;
    }

    @Override
    public int displacement() {
        return 4200;
    }
}
