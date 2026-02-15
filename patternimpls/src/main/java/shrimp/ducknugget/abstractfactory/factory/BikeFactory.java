package shrimp.ducknugget.abstractfactory.factory;

import shrimp.ducknugget.abstractfactory.parts.BikeFrame;
import shrimp.ducknugget.abstractfactory.parts.Engine;
import shrimp.ducknugget.abstractfactory.parts.Frame;
import shrimp.ducknugget.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.abstractfactory.parts.StraightSixEngine;
import shrimp.ducknugget.abstractfactory.parts.StreetGear;

public class BikeFactory implements VehicleFactory {
    @Override
    public Engine createEngine() {
        return new StraightSixEngine();
    }

    @Override
    public Frame createFrame() {
        return new BikeFrame();
    }

    @Override
    public Gearbox createGearbox() {
        return new StreetGear();
    }
}
