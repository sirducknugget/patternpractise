package shrimp.ducknugget.patternparty.creational.singleton;

/**
 * Demo implementation for singleton pattern
 */
public class TruthTeller {

    public static void main(String[] args) {
        System.out.printf("Today's truth is %d%n", Truth.getInstance().getValue());
        System.out.printf("Today's truth is still %d%n", Truth.getInstance().getValue());
    }
}
