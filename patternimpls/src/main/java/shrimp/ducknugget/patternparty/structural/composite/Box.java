package shrimp.ducknugget.patternparty.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * A box containing {@link Composite} items
 */
public class Box implements Composite {

    private final List<Composite> children;

    /**
     * Creates an empty box.
     */
    public Box() {
        this.children = new ArrayList<>();
    }

    /**
     * Adds a child item to the box.
     *
     * @param child the {@link Composite} to add
     */
    public void addChild(final Composite child) {
        this.children.add(child);
    }

    @Override
    public double calculatePrice() {
        return this.children.stream().mapToDouble(Composite::calculatePrice).sum();
    }
}
