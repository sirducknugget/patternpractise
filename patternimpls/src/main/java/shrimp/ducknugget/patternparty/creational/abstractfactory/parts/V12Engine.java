package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * V12 5.2L screaming galore
 */
public class V12Engine implements Engine {
    @Override
    public int cylinders() {
        return 12;
    }

    @Override
    public int displacement() {
        return 5200;
    }
}
