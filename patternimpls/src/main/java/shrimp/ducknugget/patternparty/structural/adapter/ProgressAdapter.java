package shrimp.ducknugget.patternparty.structural.adapter;

/**
 * Adapter interface to make things compatible with {@link ProgressBarPrinter}
 *
 * @param <T> the adapted class
 */
public interface ProgressAdapter<T> {

    /**
     * Converts whatever the adapted class returns to an integer that can be handled by {@link ProgressBarPrinter}.
     *
     * @param value the adapted instance
     * @return an int of the interval {@code [0, 100]}
     */
    int adaptProgress(T value);
}
