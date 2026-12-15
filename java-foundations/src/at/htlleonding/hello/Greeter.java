package at.htlleonding.hello;

public class Greeter {

    private final String mGreeting;

    public Greeter() {
        this("Hello");
    }

    public Greeter(String greeting) {
        mGreeting = greeting;
    }

    public String greet(String name) {
        return mGreeting + ", " + name + "!";
    }

    // Extension 4: one greeting per line, look for the goto in javap -c
    public String greetAll(String[] names) {
        StringBuilder text = new StringBuilder();
        for (String name : names) {
            text.append(greet(name)).append('\n');
        }
        return text.toString();
    }
}
