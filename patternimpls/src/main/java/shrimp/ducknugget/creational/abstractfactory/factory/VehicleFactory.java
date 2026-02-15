package shrimp.ducknugget.creational.abstractfactory.factory;

import shrimp.ducknugget.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.creational.abstractfactory.parts.Gearbox;

public interface VehicleFactory {
    Engine createEngine();

    Frame createFrame();

    Gearbox createGearbox();
}
