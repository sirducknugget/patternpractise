package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Gearbox abstraction
 */
public interface Gearbox {
    /**
     * @return if the gears are straight cut (except reverse).
     */
    boolean straightCut();

    /**
     * @return amount of gears. Not counting reverse
     */
    int gears();
}
