package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Gear for consumer cars. 6 gears, helical.
 */
public class StreetGear implements Gearbox {
    @Override
    public boolean straightCut() {
        return false;
    }

    @Override
    public int gears() {
        return 6;
    }
}
