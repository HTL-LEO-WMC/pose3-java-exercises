package at.htlleonding.patterns.service;

import at.htlleonding.patterns.drinks.Espresso;
import at.htlleonding.patterns.drinks.Tea;

public class AbstractFactoryDemo {

    public static void main(String[] args) {
        boolean takeaway = args.length > 0 && args[0].equals("takeaway");
        ServiceFactory factory = takeaway ? new TakeawayFactory() : new InHouseFactory();   // chosen once

        Barista barista = new Barista(factory);
        barista.serve(new Espresso());
        barista.serve(new Tea());
    }
}
