package shrimp.ducknugget.patternparty.structural.bridge.implementation;

/**
 * Receives advanced radio waves and translates them into other radio waves in the visible spectrum.
 * Really advanced technology!
 * <p>
 * Volume is clipped at {@code 0} and {@code 100}, channels loop around. Max channel is {@value TV#MAX_CHANNEL}
 */
public class TV implements Device {

    private static final int MAX_CHANNEL = 65536;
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
        System.out.println("TV enabled");
    }

    @Override
    public void disable() {
        this.enabled = false;
        System.out.println("TV disabled");
    }

    @Override
    public int getVolume() {
        return this.volume;
    }

    @Override
    public void setVolume(final int percent) {
        if (percent < 0) {
            this.volume = 0;
            System.out.println("TV volume cannot go below 0. TV volume set to 0");
            return;
        }
        if (percent > 100) {
            this.volume = 100;
            System.out.println("TV volume cannot go above 100. TV volume set to 100");
            return;
        }
        this.volume = percent;
        System.out.println("TV volume set to " + this.volume);
    }

    @Override
    public int getChannel() {
        return this.channel;
    }

    @Override
    public void setChannel(final int channel) {
        if (channel < 0) {
            this.channel = MAX_CHANNEL;
            System.out.printf("TV channels loop around. TV channel set to %d%n", MAX_CHANNEL);
            return;
        }
        if (channel > MAX_CHANNEL) {
            this.channel = 0;
            System.out.println("TV channels loop around. TV channel set to 0");
            return;
        }
        this.channel = channel;
        System.out.println("TV channel set to " + this.channel);
    }
}
