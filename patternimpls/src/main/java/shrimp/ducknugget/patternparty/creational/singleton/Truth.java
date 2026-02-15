package shrimp.ducknugget.patternparty.creational.singleton;

import java.util.Random;

/**
 * Singleton demo.
 * I admit, I have been more creative.
 */
public class Truth {

    private static Truth INSTANCE;

    private final int value;

    private Truth() {
        this.value = new Random().nextInt(1000);
    }

    public int getValue() {
        return this.value;
    }

    public static Truth getInstance() {
        if (INSTANCE == null) {
            Truth.INSTANCE = new Truth();
        }
        return INSTANCE;
    }
}
