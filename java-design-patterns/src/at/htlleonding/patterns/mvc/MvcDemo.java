package at.htlleonding.patterns.mvc;

public class MvcDemo {

    public static void main(String[] args) {
        Order model = new Order();
        OrderView view = new OrderView();
        new OrderController(model, view);            // wiring, once

        view.simulateInput("checkout");
        view.simulateInput("add espresso");
        view.simulateInput("add cola");
        view.simulateInput("add tea");
        view.simulateInput("checkout");
    }
}
