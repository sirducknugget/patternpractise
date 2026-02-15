package shrimp.ducknugget.abstractfactory.factory;

import shrimp.ducknugget.abstractfactory.parts.BusFrame;
import shrimp.ducknugget.abstractfactory.parts.Engine;
import shrimp.ducknugget.abstractfactory.parts.Frame;
import shrimp.ducknugget.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.abstractfactory.parts.TruckGear;
import shrimp.ducknugget.abstractfactory.parts.V12Engine;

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
