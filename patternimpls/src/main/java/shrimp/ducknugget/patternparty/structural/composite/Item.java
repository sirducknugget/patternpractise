package shrimp.ducknugget.patternparty.structural.composite;

/**
 * An item with a price.
 */
public class Item implements Composite {

    private final double price;

    /**
     * Instantiates an {@link Item} with the given price
     *
     * @param price the price of the item
     */
    public Item(final double price) {
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }

    @Override
    public double calculatePrice() {
        return this.price;
    }
}
