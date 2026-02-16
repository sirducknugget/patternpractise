package shrimp.ducknugget.patternparty.structural.bridge.abstraction;

import shrimp.ducknugget.patternparty.structural.bridge.implementation.Device;

/**
 * A simple remote to control a {@link Device}.
 * <p>
 * Abstraction part of the bridge pattern.
 */
public class RemoteController {

    protected Device device;

    /**
     * Instantiates a remote for the given {@link Device}.
     *
     * @param device the device to create the remote for.
     */
    public RemoteController(final Device device) {
        this.device = device;
    }

    /**
     * Switches the device on or off, depending on its current state.
     */
    public void togglePower() {
        if (this.device.isEnabled()) {
            this.device.disable();
        } else {
            this.device.enable();
        }
    }

    /**
     * Increase the volume of the device by 1.
     */
    public void volumeUp() {
        this.device.setVolume(this.device.getVolume() + 1);
    }

    /**
     * Decrease the volume of the device by 1.
     */
    public void volumeDown() {
        this.device.setVolume(this.device.getVolume() - 1);
    }

    /**
     * Increase the channel of the device by 1.
     */
    public void channelUp() {
        this.device.setChannel(this.device.getChannel() + 1);
    }

    /**
     * Decrease the channel of the device by 1.
     */
    public void channelDown() {
        this.device.setChannel(this.device.getChannel() - 1);
    }
}
