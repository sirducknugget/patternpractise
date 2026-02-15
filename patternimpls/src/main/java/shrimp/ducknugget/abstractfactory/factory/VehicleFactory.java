package shrimp.ducknugget.abstractfactory.factory;

import shrimp.ducknugget.abstractfactory.parts.Engine;
import shrimp.ducknugget.abstractfactory.parts.Frame;
import shrimp.ducknugget.abstractfactory.parts.Gearbox;

public interface VehicleFactory {
    Engine createEngine();

    Frame createFrame();

    Gearbox createGearbox();
}
