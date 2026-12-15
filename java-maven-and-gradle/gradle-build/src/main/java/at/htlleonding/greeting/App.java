package at.htlleonding.greeting;

public class App {

    public static void main(String[] args) {
        GreetingConfig config = GreetingConfig.load();
        String name = args.length > 0 ? args[0] : config.defaultName();
        Greeter greeter = new Greeter(config.greeting());
        System.out.println(greeter.greet(name));
    }
}
