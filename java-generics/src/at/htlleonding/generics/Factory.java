package at.htlleonding.generics;

// Step 8: a type token. new T() is impossible, so the caller hands in the Class object.
public class Factory<T> {

    private final Class<T> mType;

    public Factory(Class<T> type) {
        mType = type;
    }

    public T create() throws ReflectiveOperationException {
        return mType.getDeclaredConstructor().newInstance();
    }

    public boolean isInstance(Object candidate) {
        return mType.isInstance(candidate);
    }

    public String typeName() {
        return mType.getSimpleName();
    }
}
