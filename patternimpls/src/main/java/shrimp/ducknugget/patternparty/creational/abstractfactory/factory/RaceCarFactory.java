package shrimp.ducknugget.patternparty.creational.abstractfactory.factory;

import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.BoxerEngine;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.GT3Frame;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Gearbox;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.RaceGear;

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
