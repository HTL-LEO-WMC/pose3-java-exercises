package at.htlleonding.greeting;

public class App {

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "World";
        Greeter greeter = new Greeter("Hello");
        System.out.println(greeter.greet(name));
    }
}
