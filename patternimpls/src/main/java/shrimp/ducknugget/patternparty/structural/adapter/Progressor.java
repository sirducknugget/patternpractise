package shrimp.ducknugget.patternparty.structural.adapter;

/**
 * Progresses at an interval of {@code [0, 1]}
 */
public class Progressor {

    private final double progress;

    /**
     * Instantiated a {@link Progressor} with the given progress value.
     *
     * @param progress the progress value to set
     */
    public Progressor(final double progress) {
        this.progress = progress;
    }

    public double getProgress() {
        return this.progress;
    }

}
