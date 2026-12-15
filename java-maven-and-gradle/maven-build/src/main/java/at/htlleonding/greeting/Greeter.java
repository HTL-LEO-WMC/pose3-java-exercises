package at.htlleonding.greeting;

public class Greeter {

    private final String mGreeting;

    public Greeter(String greeting) {
        mGreeting = greeting;
    }

    public String greet(String name) {
        return mGreeting + ", " + name + "!";
    }
}
