package shrimp.ducknugget.abstractfactory.factory;

import shrimp.ducknugget.abstractfactory.parts.BoxerEngine;
import shrimp.ducknugget.abstractfactory.parts.Engine;
import shrimp.ducknugget.abstractfactory.parts.Frame;
import shrimp.ducknugget.abstractfactory.parts.GT3Frame;
import shrimp.ducknugget.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.abstractfactory.parts.RaceGear;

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
