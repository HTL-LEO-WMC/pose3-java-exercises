package at.htlleonding.fleet.model;

public record Trip(String from, String to, int km) {

    public Trip {                                        // compact constructor: validate, then assign
        if (km <= 0) {
            throw new IllegalArgumentException("km must be positive: " + km);
        }
    }

    public boolean isLong() {
        return km > 100;
    }
}
