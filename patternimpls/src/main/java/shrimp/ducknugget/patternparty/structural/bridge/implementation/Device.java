package shrimp.ducknugget.patternparty.structural.bridge.implementation;

/**
 * Generalization for various electrical appliances.
 * <p>
 * Implementation part of the bridge pattern.
 */
public interface Device {
    boolean isEnabled();

    /**
     * Enables the device
     */
    void enable();

    /**
     * Disables the device
     */
    void disable();

    int getVolume();

    void setVolume(final int percent);

    int getChannel();

    void setChannel(final int channel);
}
