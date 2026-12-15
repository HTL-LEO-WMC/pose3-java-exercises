package at.htlleonding.generics;

// Step 7: overriding an erased method. javap shows the bridge the compiler adds.
public class IntBox extends Box<Integer> {

    @Override
    public void set(Integer value) {
        if (value < 0) {
            throw new IllegalArgumentException("no negative numbers, got " + value);
        }
        super.set(value);
    }
}
