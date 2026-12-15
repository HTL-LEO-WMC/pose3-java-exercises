package at.htlleonding.fleet.model;

public enum FuelType {
    PETROL(1.65, "l"),                                   // constructor calls, one per constant
    DIESEL(1.55, "l"),
    ELECTRIC(0.30, "kWh");

    private final double mPricePerUnit;
    private final String mUnit;

    FuelType(double pricePerUnit, String unit) {         // implicitly private
        mPricePerUnit = pricePerUnit;
        mUnit = unit;
    }

    public double cost(double units) {
        return units * mPricePerUnit;
    }

    public String unit() {
        return mUnit;
    }
}
