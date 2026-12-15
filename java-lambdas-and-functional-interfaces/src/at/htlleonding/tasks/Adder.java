package at.htlleonding.tasks;

public class Adder extends Calculator {

    // step 1: the anonymous class, kept for comparison
    public Double addVerbose(Double a, Double b) {
        return calculate(a, b, new Operation<Double>() {
            @Override
            public Double exec(Double x, Double y) {
                return x + y;
            }
        });
    }

    // step 1: the lambda, everything the compiler already knew struck out
    public Double add(Double a, Double b) {
        return calculate(a, b, (x, y) -> x + y);
    }

    // step 2: the method that already exists
    public Double addByReference(Double a, Double b) {
        return calculate(a, b, Double::sum);
    }

    // step 3: a lambda reads its surroundings
    public Integer addPlus5(Integer a, Integer b) {
        int c = 5;
        return calculate(a, b, (x, y) -> x + y + c);
    }

    // step 3: the array workaround, and why a return value is better
    public Integer addAndRemember(Integer a, Integer b) {
        int[] lastSum = { 0 };                      // the ARRAY is effectively final
        Integer result = calculate(a, b, (x, y) -> {
            lastSum[0] = x + y;                     // its element is not
            return lastSum[0];
        });
        System.out.println("remembered: " + lastSum[0]);
        return result;
    }
}
