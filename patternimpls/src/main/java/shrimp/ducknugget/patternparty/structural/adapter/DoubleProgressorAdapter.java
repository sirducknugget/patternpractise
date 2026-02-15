package shrimp.ducknugget.patternparty.structural.adapter;

/**
 * Adapts {@link Progressor} values to {@link Integer} (unboxed).
 */
public class DoubleProgressorAdapter implements ProgressAdapter<Progressor> {

    @Override
    public int adaptProgress(final Progressor progressor) {
        if (progressor == null) {
            throw new IllegalArgumentException("progressor is null");
        }
        return (int) (progressor.getProgress() * 100);
    }
}
