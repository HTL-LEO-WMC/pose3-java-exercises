package at.htlleonding.patterns.singleton;

import java.util.Locale;

public class SingletonDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("-- eager --");
        Config a = Config.getMe();
        Config b = Config.getMe();
        System.out.println("same instance: " + (a == b));
        System.out.println(a.getShopName() + ", prices in " + a.getCurrency());

        System.out.println("-- lazy, broken --");
        Thread t1 = new Thread(LazyConfig::getMe, "customer-1");
        Thread t2 = new Thread(LazyConfig::getMe, "customer-2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("LazyConfig instances created: " + LazyConfig.createdInstances());

        System.out.println("-- lazy, holder idiom --");
        Thread t3 = new Thread(Registry::getMe, "customer-3");
        Thread t4 = new Thread(Registry::getMe, "customer-4");
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println("Registry instances created: " + Registry.createdInstances());
        Registry.getMe().register("opening", "07:00");
        System.out.println("opening at " + Registry.getMe().lookup("opening"));

        System.out.println("-- enum --");
        System.out.printf(Locale.ROOT, "espresso costs %.2f%n", PriceList.INSTANCE.priceOf("espresso"));
    }
}
