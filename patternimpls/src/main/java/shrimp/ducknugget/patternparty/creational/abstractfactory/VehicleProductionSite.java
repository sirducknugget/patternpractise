package shrimp.ducknugget.patternparty.creational.abstractfactory;

import shrimp.ducknugget.patternparty.creational.abstractfactory.factory.BikeFactory;
import shrimp.ducknugget.patternparty.creational.abstractfactory.factory.BusFactory;
import shrimp.ducknugget.patternparty.creational.abstractfactory.factory.RaceCarFactory;
import shrimp.ducknugget.patternparty.creational.abstractfactory.factory.VehicleFactory;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Engine;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Frame;
import shrimp.ducknugget.patternparty.creational.abstractfactory.parts.Gearbox;

import java.util.List;

/**
 * Demo application of abstract factory pattern
 */
public class VehicleProductionSite {

    public static void main(String[] args) {
        final List<VehicleFactory> factories = List.of(new BikeFactory(), new BusFactory(), new RaceCarFactory());

        for (final VehicleFactory factory : factories) {
            System.out.printf("Running %s%n", factory.getClass().getSimpleName());
            System.out.println("––––––––––––––––––––––––––");
            final Engine engine = factory.createEngine();
            final Gearbox gearbox = factory.createGearbox();
            final Frame frame = factory.createFrame();
            System.out.printf("\tFrame: %d wheels%n", frame.wheelCount());
            System.out.printf("\tEngine: %d cylinders, %.1fL displacement%n", engine.cylinders(), engine.displacement() / 1_000d);
            System.out.printf("\tGearbox %d gears%s%n%n", gearbox.gears(), (gearbox.straightCut() ? " straight cut" : ""));
        }
    }
}
