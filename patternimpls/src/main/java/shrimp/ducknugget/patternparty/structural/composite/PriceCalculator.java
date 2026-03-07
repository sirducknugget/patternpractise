package shrimp.ducknugget.patternparty.structural.composite;

/**
 * Demo implementation of the composite pattern
 */
public class PriceCalculator {

    public static void main(String[] args) {
        final Box bigBox = new Box();
        final Box smallerBox = new Box();
        final Box evenSmallerBox = new Box();

        bigBox.addChild(new Item(4.99d));

        smallerBox.addChild(new Item(9.95d));
        smallerBox.addChild(new Item(1.49d));
        smallerBox.addChild(new Item(2.49d));
        smallerBox.addChild(new Item(1.79d));

        evenSmallerBox.addChild(new Item(17.49d));
        evenSmallerBox.addChild(new Item(5.99d));

        smallerBox.addChild(evenSmallerBox);

        bigBox.addChild(smallerBox);

        System.out.printf("Price of items in evenSmallerBox: %.2f%n", evenSmallerBox.calculatePrice());
        System.out.printf("Price of items in smallerBox:     %.2f%n", smallerBox.calculatePrice());
        System.out.printf("Total price of items:             %.2f%n", bigBox.calculatePrice());
    }
}
