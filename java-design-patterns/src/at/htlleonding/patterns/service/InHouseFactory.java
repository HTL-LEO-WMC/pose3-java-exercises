package at.htlleonding.patterns.service;

// ConcreteFactory: the family for guests who sit down
public class InHouseFactory implements ServiceFactory {

    @Override
    public Cup createCup() {
        return new PorcelainCup();
    }

    @Override
    public Spoon createSpoon() {
        return new SilverSpoon();
    }
}
