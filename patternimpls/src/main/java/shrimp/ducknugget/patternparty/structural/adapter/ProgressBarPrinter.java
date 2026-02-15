package shrimp.ducknugget.patternparty.structural.adapter;

import java.util.Arrays;

/**
 * Prints a fancy progress bar to the console
 */
public class ProgressBarPrinter {
    // progress indicator chars: █ ▓ ▒ ░

    /**
     * Print a bar for the given value between {@code 0} and {@code 100}, inclusive.
     *
     * @param progress the progress to print
     */
    public static void print(final int progress) {
        if (progress > 100 || progress < 0) {
            throw new IllegalArgumentException("Only values between 0 and 100 are allowed! (%d)".formatted(progress));
        }
        final String[] progressChars = new String[50];
        Arrays.fill(progressChars, " ");
        for (int i = 0; i < progress / 2; i++) {
            progressChars[i] = "█";
        }
        if (progress % 2 == 1) {
            progressChars[progress / 2] = "░";
        }
        System.out.printf("%3d%% [%s]%n", progress, String.join("", progressChars));
    }
}
