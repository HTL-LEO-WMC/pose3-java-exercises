package at.htlleonding.generics;

// Step 5: an upper bound. T is at least a Number, so Number's methods are available.
public class NaturalNumber<T extends Number> {

    private final T mValue;

    public NaturalNumber(T value) {
        mValue = value;
    }

    public boolean isEven() {
        return mValue.intValue() % 2 == 0;
    }

    public double half() {
        return mValue.doubleValue() / 2;
    }

    public T get() {
        return mValue;
    }
}
