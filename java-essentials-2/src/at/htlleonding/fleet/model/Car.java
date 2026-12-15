package at.htlleonding.fleet.model;

public final class Car extends Vehicle {

    private final int mSeats;

    public Car(String plate, String name, int seats) {
        super(plate, name);                              // the superclass part first
        mSeats = seats;
    }

    public Car(String plate, String name) {              // overloading replaces a default parameter
        this(plate, name, 5);
    }

    @Override
    public int wheels() {
        return 4;
    }

    @Override
    public String describe() {
        return super.describe() + ", " + mSeats + " seats";
    }
}
