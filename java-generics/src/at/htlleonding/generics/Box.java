package at.htlleonding.generics;

/**
 * A box that holds one value of type T.
 * @param <T> the type of the value being boxed
 */
public class Box<T> {

    private T mValue;

    public void set(T value) {
        mValue = value;
    }

    public T get() {
        return mValue;
    }

    public boolean isEmpty() {
        return mValue == null;
    }

    @Override
    public String toString() {
        return "Box[" + mValue + "]";
    }
}
