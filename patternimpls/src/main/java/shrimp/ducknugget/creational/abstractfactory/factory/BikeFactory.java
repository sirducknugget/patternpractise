package shrimp.ducknugget.creational.abstractfactory.factory;

import shrimp.ducknugget.creational.abstractfactory.parts.BikeFrame;
import shrimp.ducknugget.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.creational.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.creational.abstractfactory.parts.StraightSixEngine;
import shrimp.ducknugget.creational.abstractfactory.parts.StreetGear;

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
