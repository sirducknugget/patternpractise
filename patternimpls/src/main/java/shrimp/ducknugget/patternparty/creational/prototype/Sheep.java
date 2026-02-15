package shrimp.ducknugget.patternparty.creational.prototype;

import java.util.UUID;

/**
 * Wooly and fluffy. Usually.
 */
public class Sheep implements Cloneable<Sheep> {

    private final int legs;
    private final String color;
    private final String uuid;

    /**
     * Creates an instance with legs and colored wool.
     *
     * @param legs  the amount of legs
     * @param color the color of the wool
     */
    public Sheep(final int legs, final String color) {
        this.legs = legs;
        this.color = color;
        this.uuid = UUID.randomUUID().toString();
    }

    private Sheep(final Sheep prototype) {
        this(prototype.legs, prototype.color);
    }

    @Override
    public Sheep clone() {
        return new Sheep(this);
    }

    @Override
    public String toString() {
        return "A %s sheep with %d legs and id %s".formatted(this.color, this.legs, this.uuid);
    }
}
