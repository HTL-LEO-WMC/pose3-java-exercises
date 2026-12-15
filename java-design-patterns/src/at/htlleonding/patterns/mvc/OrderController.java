package at.htlleonding.patterns.mvc;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Espresso;
import at.htlleonding.patterns.drinks.Tea;

// Controller: reacts to the view, changes the model, the model tells the view to redraw
public class OrderController {

    private final Order mModel;
    private final OrderView mView;

    public OrderController(Order model, OrderView view) {
        mModel = model;
        mView = view;
        mView.onAdd(this::addDrink);                 // view -> controller
        mView.onCheckout(this::checkout);
        mModel.addListener(() -> mView.render(mModel));   // model -> view, Observer
    }

    private void addDrink(String name) {
        Drink drink = switch (name.toLowerCase()) {
            case "espresso" -> new Espresso();
            case "tea" -> new Tea();
            default -> null;
        };
        if (drink == null) {
            mView.showError("we do not serve " + name);
            return;
        }
        mModel.add(drink);
    }

    private void checkout() {
        try {
            mModel.checkout();
        } catch (IllegalStateException e) {
            mView.showError(e.getMessage());
        }
    }
}
