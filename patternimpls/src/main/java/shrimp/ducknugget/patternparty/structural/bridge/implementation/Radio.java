package shrimp.ducknugget.patternparty.structural.bridge.implementation;

/**
 * Receives radio waves and translates them into airwaves.
 * Advanced technology.
 * <p>
 * Volume is clipped at {@code 0} and {@code 100}, channels are clipped at {@code 0} and {@value Radio#MAX_CHANNEL}
 */
public class Radio implements Device {

    private static final int MAX_CHANNEL = 100;
    private boolean enabled = false;
    private int volume = 0;
    private int channel = 0;

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void enable() {
        this.enabled = true;
        System.out.println("Radio enabled");
    }

    @Override
    public void disable() {
        this.enabled = false;
        System.out.println("Radio disabled");
    }

    @Override
    public int getVolume() {
        return this.volume;
    }

    @Override
    public void setVolume(final int percent) {
        if (percent < 0) {
            this.volume = 0;
            System.out.println("Radio volume cannot go below 0. Radio volume set to 0");
            return;
        }
        if (percent > 100) {
            this.volume = 100;
            System.out.println("Radio volume cannot go above 100. Radio volume set to 100");
            return;
        }
        this.volume = percent;
        System.out.println("Radio volume set to " + this.volume);
    }

    @Override
    public int getChannel() {
        return this.channel;
    }

    @Override
    public void setChannel(final int channel) {
        if (channel < 0) {
            this.channel = 0;
            System.out.println("Radio channel cannot go below 0. Radio channel set to 0");
            return;
        }
        if (channel > MAX_CHANNEL) {
            this.channel = MAX_CHANNEL;
            System.out.printf("Radio channel cannot go above %d. Radio channel set to %d%n", MAX_CHANNEL, MAX_CHANNEL);
            return;
        }
        this.channel = channel;
        System.out.println("Radio channel set to " + this.channel);
    }
}
