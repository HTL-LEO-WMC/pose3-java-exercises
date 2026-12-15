package at.htlleonding.generics;

// Step 3: a record implements the generic interface, both parameters passed through
public record Entry<K, V>(K key, V value) implements Pair<K, V> {

    @Override
    public K getKey() {
        return key;
    }

    @Override
    public V getValue() {
        return value;
    }
}
