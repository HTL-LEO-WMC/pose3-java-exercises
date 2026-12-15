package at.htlleonding.patterns.observer;

public class ObserverDemo {

    public static void main(String[] args) {
        OrderBoard board = new OrderBoard();

        CounterDisplay display = new CounterDisplay("counter");
        board.attach(display);
        board.attach(event -> System.out.println("[log] " + event));      // a lambda is an observer too

        board.announce("Espresso");
        board.announce("Tea with milk");

        board.detach(display);
        board.announce("Espresso");                                      // only the log hears this one
    }
}
