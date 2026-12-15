package at.htlleonding.fleet.model;

import java.util.Objects;

public sealed abstract class Vehicle permits Car, Truck, EBike {

    public static final int MAX_NAME_LENGTH = 20;       // once per class, a constant
    private static int sCreated;                         // once per class, shared by all objects

    private final String mPlate;                         // per object, assigned exactly once
    protected String mName;                              // protected: subclasses AND the package
    private int mKilometres;                             // implicitly 0

    static {                                             // 1: once, when the class is loaded
        System.out.println("[Vehicle class loaded]");
    }

    {                                                    // 2: per object, before the constructor body
        sCreated++;
    }

    protected Vehicle(String plate, String name) {       // 3: the constructor body runs last
        mPlate = Objects.requireNonNull(plate, "plate must not be null");
        rename(name);
    }

    public abstract int wheels();                        // every subclass must answer

    public String describe() {
        return "%s %s (%d wheels, %d km)".formatted(getClass().getSimpleName(), mName, wheels(), mKilometres);
    }

    public void drive(int km) {
        if (km < 0) {
            throw new IllegalArgumentException("km must not be negative: " + km);
        }
        mKilometres += km;
    }

    public void rename(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("name too long: " + name);
        }
        mName = name;
    }

    public String getPlate() {
        return mPlate;
    }

    public String getName() {
        return mName;
    }

    public int getKilometres() {
        return mKilometres;
    }

    public static int created() {
        return sCreated;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + mPlate + ", " + mName + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Vehicle other = (Vehicle) o;
        return mPlate.equals(other.mPlate);              // a vehicle is identified by its plate
    }

    @Override
    public int hashCode() {
        return Objects.hash(mPlate);
    }
}
