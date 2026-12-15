package at.htlleonding.patterns.drinks;

// ConcreteDecorator
public class Sugar extends Extra {

    public Sugar(Drink drink) {
        super(drink);
    }

    @Override
    public String getName() {
        return super.getName() + " with sugar";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.20;
    }
}
