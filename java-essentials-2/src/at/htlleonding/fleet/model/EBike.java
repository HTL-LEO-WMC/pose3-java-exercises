package at.htlleonding.fleet.model;

public non-sealed class EBike extends Vehicle implements Electric {

    private final int mRangeKm;

    public EBike(String plate, String name, int rangeKm) {
        super(plate, name);
        mRangeKm = rangeKm;
    }

    @Override
    public int wheels() {
        return 2;
    }

    @Override
    public int rangeKm() {
        return mRangeKm;
    }
}
