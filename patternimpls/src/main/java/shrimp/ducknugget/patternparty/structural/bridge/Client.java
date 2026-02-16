package shrimp.ducknugget.patternparty.structural.bridge;

import shrimp.ducknugget.patternparty.structural.bridge.abstraction.AdvancedRemote;
import shrimp.ducknugget.patternparty.structural.bridge.abstraction.RemoteController;
import shrimp.ducknugget.patternparty.structural.bridge.implementation.Device;
import shrimp.ducknugget.patternparty.structural.bridge.implementation.Radio;
import shrimp.ducknugget.patternparty.structural.bridge.implementation.TV;

/**
 * Demo implementation of the bridge pattern
 */
public class Client {

    public static void main(final String[] args) {
        final Device radio = new Radio();
        final RemoteController radioRemote = new RemoteController(radio);
        radioRemote.togglePower();
        radioRemote.channelDown();
        radioRemote.channelUp();
        radioRemote.channelUp();
        radioRemote.volumeDown();
        radioRemote.togglePower();

        final Device tv = new TV();
        final AdvancedRemote tvRemote = new AdvancedRemote(tv);
        tvRemote.togglePower();
        tvRemote.channelDown();
        tvRemote.channelUp();
        tvRemote.channelUp();
        tvRemote.volumeUp();
        tvRemote.volumeDown();
        tvRemote.volumeDown();
        tvRemote.volumeUp();
        tvRemote.volumeUp();
        tvRemote.volumeUp();
        tvRemote.volumeUp();
        tvRemote.mute();
        tvRemote.togglePower();
    }
}
