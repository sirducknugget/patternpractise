package shrimp.ducknugget.patternparty.creational.prototype;

import java.util.List;

/**
 * Demo implementation of the prototype pattern
 */
public class SheepPen {

    public static void main(String[] args) {
        final Sheep blackie = new Sheep(4, "black");
        final Sheep whiteie = new Sheep(5, "white");
        final Sheep lumpy = new Sheep(0, "gray");
        final List<Sheep> herd = List.of(blackie, whiteie, lumpy, blackie.clone(), whiteie.clone());

        herd.forEach(System.out::println);
    }
}
