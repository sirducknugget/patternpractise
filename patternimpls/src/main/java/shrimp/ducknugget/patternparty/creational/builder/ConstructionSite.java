package shrimp.ducknugget.patternparty.creational.builder;

/**
 * Demo implementation of the builder pattern
 */
public class ConstructionSite {

    public static void main(String[] args) {
        final House mudHouse = new House.Builder()
                .withMaterial("mud")
                .withRooms(1)
                .withWindows(0)
                .withRooms(1)
                .build();
        System.out.println(mudHouse);

        final House hotel = new House.Builder()
                .withMaterial("concrete, steel and glass")
                .withRooms(80)
                .withDoors(84)
                .withWindows(110)
                .build();
        System.out.println(hotel);
    }
}
