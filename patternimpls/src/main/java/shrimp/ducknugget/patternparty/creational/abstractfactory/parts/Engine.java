package shrimp.ducknugget.patternparty.creational.abstractfactory.parts;

/**
 * Engine abstraction
 */
public interface Engine {
    /**
     * @return the cylinder count of the engine
     */
    int cylinders();

    /**
     * @return the engine displacement in ml
     */
    int displacement();
}
