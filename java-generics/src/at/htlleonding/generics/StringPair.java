package at.htlleonding.generics;

// Step 3: K is fixed to String, V stays open
public class StringPair<V> implements Pair<String, V> {

    private final String mKey;
    private final V mValue;

    public StringPair(String key, V value) {
        mKey = key;
        mValue = value;
    }

    @Override
    public String getKey() {
        return mKey;
    }

    @Override
    public V getValue() {
        return mValue;
    }

    @Override
    public String toString() {
        return mKey + "=" + mValue;
    }
}
