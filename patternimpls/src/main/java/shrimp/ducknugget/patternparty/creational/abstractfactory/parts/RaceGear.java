package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Gear box for racing. 7 straight cut gears.
 */
public class RaceGear implements Gearbox {
    @Override
    public boolean straightCut() {
        return true;
    }

    @Override
    public int gears() {
        return 7;
    }
}
