package at.htlleonding.hello;

public class HelloWorld {

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "World";
        Greeter greeter = new Greeter();
        System.out.println(greeter.greet(name));
    }
}
