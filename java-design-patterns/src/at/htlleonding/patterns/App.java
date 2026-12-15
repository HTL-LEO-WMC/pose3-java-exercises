package at.htlleonding.patterns;

import at.htlleonding.patterns.singleton.Config;

// The entry point of the starter. Every pattern gets its own demo class next to it.
public class App {

    public static void main(String[] args) {
        System.out.println("Welcome to " + Config.getMe().getShopName());
        System.out.println("Demos: singleton.SingletonDemo, factory.FactoryDemo, service.AbstractFactoryDemo,");
        System.out.println("       observer.ObserverDemo, decorator.DecoratorDemo, spotting.JdkPatterns,");
        System.out.println("       mvc.MvcDemo, mvvm.MvvmDemo");
    }
}
