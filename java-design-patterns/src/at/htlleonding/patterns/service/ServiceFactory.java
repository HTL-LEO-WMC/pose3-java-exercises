package at.htlleonding.patterns.service;

// AbstractFactory: one method per product of the family
public interface ServiceFactory {

    Cup createCup();

    Spoon createSpoon();
}
