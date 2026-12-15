package at.htlleonding.patterns.factory;

import java.util.List;

public class FactoryDemo {

    public static void main(String[] args) {
        List<DrinkCreator> creators = List.of(new EspressoCreator(), new TeaCreator());
        for (DrinkCreator creator : creators) {
            creator.serve();
        }
    }
}
