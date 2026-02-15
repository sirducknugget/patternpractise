package shrimp.ducknugget.patternparty.creational.builder;

/**
 * A house for people to live in.
 */
public class House {
    private final String material;
    private final int rooms;
    private final int windows;
    private final int doors;

    private House(final String material, final int rooms, final int windows, final int doors) {
        this.material = material;
        this.rooms = rooms;
        this.windows = windows;
        this.doors = doors;
    }

    @Override
    public String toString() {
        return "A house built from %s. It has %d rooms, %d windows, %d doors.".formatted(this.material, this.rooms, this.windows, this.doors);
    }

    /**
     * Let's build a {@link House}!
     */
    public static class Builder {
        private String material;
        private int rooms;
        private int windows;
        private int doors;

        /**
         * Sets the house's building material.
         *
         * @param material the material to build the house from
         * @return the Builder instance
         */
        public Builder withMaterial(final String material) {
            this.material = material;
            return this;
        }

        /**
         * Sets the house's room count.
         *
         * @param rooms how many rooms the house should have
         * @return the Builder instance
         */
        public Builder withRooms(final int rooms) {
            this.rooms = rooms;
            return this;
        }

        /**
         * Sets the house's window count.
         *
         * @param windows how many windows the house should have
         * @return the Builder instance
         */
        public Builder withWindows(final int windows) {
            this.windows = windows;
            return this;
        }

        /**
         * Sets the house's door count.
         *
         * @param doors how many doors the house should have
         * @return the Builder instance
         */
        public Builder withDoors(final int doors) {
            this.doors = doors;
            return this;
        }

        /**
         * Construct the {@link House}!
         *
         * @return the created House instance
         */
        public House build() {
            return new House(this.material, this.rooms, this.windows, this.doors);
        }
    }
}
