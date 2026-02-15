package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Heavy-duty gearbox. 6 gears, split (12 total).
 */
public class TruckGear implements Gearbox {
    @Override
    public boolean straightCut() {
        return false;
    }

    @Override
    public int gears() {
        return 12;
    }
}
