package at.htlleonding.patterns.drinks;

// ConcreteDecorator
public class Milk extends Extra {

    public Milk(Drink drink) {
        super(drink);
    }

    @Override
    public String getName() {
        return super.getName() + " with milk";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.50;
    }
}
