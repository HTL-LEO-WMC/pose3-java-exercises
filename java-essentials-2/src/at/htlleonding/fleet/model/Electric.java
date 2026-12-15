package at.htlleonding.fleet.model;

public interface Electric {

    int rangeKm();                                       // implicitly public abstract

    default String chargeHint() {                        // a default method: code in an interface
        return "charge every " + rangeKm() + " km";
    }
}
