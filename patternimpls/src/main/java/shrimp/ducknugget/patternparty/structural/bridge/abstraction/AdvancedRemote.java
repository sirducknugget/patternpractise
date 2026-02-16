package shrimp.ducknugget.patternparty.structural.bridge.abstraction;

import shrimp.ducknugget.patternparty.structural.bridge.implementation.Device;

/**
 * A more advanced version of {@link RemoteController} that provides additional
 * functionality to control a device (more buttons!!!).
 */
public class AdvancedRemote extends RemoteController {

    /**
     * Instantiates an advanced remote for the given {@link Device}.
     *
     * @param device the device to create the remote for.
     */
    public AdvancedRemote(final Device device) {
        super(device);
    }

    /**
     * Set the device volume to 0.
     */
    public void mute() {
        this.device.setVolume(0);
    }
}
