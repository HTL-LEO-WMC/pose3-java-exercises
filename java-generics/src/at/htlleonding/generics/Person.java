package at.htlleonding.generics;

// Step 8: a class with a no-argument constructor, so the Factory can build one
public class Person {

    private String mName = "unnamed";

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    @Override
    public String toString() {
        return "Person[" + mName + "]";
    }
}
