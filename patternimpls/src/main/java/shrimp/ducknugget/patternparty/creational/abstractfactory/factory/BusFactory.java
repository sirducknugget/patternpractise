package shrimp.ducknugget.patternparty.creational.abstractfactory.factory;

import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.BusFrame;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.TruckGear;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.V12Engine;

public class BusFactory implements VehicleFactory {
    @Override
    public Engine createEngine() {
        return new V12Engine();
    }

    @Override
    public Frame createFrame() {
        return new BusFrame();
    }

    @Override
    public Gearbox createGearbox() {
        return new TruckGear();
    }
}
