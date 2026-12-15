package at.htlleonding.patterns.service;

// ConcreteFactory: the family for guests in a hurry
public class TakeawayFactory implements ServiceFactory {

    @Override
    public Cup createCup() {
        return new PaperCup();
    }

    @Override
    public Spoon createSpoon() {
        return new WoodenStick();
    }
}
