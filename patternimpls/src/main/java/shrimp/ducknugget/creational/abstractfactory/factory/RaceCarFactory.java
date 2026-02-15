package shrimp.ducknugget.creational.abstractfactory.factory;

import shrimp.ducknugget.creational.abstractfactory.parts.BoxerEngine;
import shrimp.ducknugget.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.creational.abstractfactory.parts.GT3Frame;
import shrimp.ducknugget.creational.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.creational.abstractfactory.parts.RaceGear;

public class RaceCarFactory implements VehicleFactory {
    @Override
    public Engine createEngine() {
        return new BoxerEngine();
    }

    @Override
    public Frame createFrame() {
        return new GT3Frame();
    }

    @Override
    public Gearbox createGearbox() {
        return new RaceGear();
    }
}
