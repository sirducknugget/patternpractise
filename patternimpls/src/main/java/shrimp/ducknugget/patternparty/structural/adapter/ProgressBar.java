package shrimp.ducknugget.patternparty.structural.adapter;

/**
 * Demo implementation of the adapter pattern
 */
public class ProgressBar {
    public static void main(final String[] args) {
        final Progressor progressor = new Progressor(0.336);
        final DoubleProgressorAdapter adapter = new DoubleProgressorAdapter();

        final int adaptedProgress = adapter.adaptProgress(progressor);

        ProgressBarPrinter.print(adaptedProgress);

    }
}
