package at.htlleonding.fleet.model;

public final class Truck extends Vehicle implements Loadable {

    private final int mMaxLoadKg;
    private int mLoadKg;

    public Truck(String plate, String name, int maxLoadKg) {
        super(plate, name);
        mMaxLoadKg = maxLoadKg;
    }

    @Override
    public int wheels() {
        return 6;
    }

    @Override
    public void load(int kg) {
        if (mLoadKg + kg > mMaxLoadKg) {
            throw new IllegalStateException("overloaded: " + (mLoadKg + kg) + " > " + mMaxLoadKg);
        }
        mLoadKg += kg;
    }

    @Override
    public int loadKg() {
        return mLoadKg;
    }

    @Override
    public String describe() {
        return super.describe() + ", " + mLoadKg + "/" + mMaxLoadKg + " kg loaded";
    }
}
