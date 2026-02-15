package shrimp.ducknugget.patternparty.creational.abstractfactory.factory;

import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Gearbox;

public interface VehicleFactory {
    Engine createEngine();

    Frame createFrame();

    Gearbox createGearbox();
}
