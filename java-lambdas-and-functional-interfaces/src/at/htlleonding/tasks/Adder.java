package at.htlleonding.tasks;

public class Adder extends Calculator {

    // Java 7 style: an anonymous class. Step 1 turns this into a lambda.
    public Double addVerbose(Double a, Double b) {
        return calculate(a, b, new Operation<Double>() {
            @Override
            public Double exec(Double x, Double y) {
                return x + y;
            }
        });
    }
}
