package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Frame for a GT3 race car
 */
public class GT3Frame implements Frame {
    @Override
    public int wheelCount() {
        return 4;
    }
}
