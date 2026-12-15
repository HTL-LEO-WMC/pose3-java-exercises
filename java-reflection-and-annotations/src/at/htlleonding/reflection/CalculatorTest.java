package at.htlleonding.reflection;

/** A test class the runner has never seen. Nothing here is called from any main method. */
class CalculatorTest {

    private Calculator mCalc;

    @BeforeEach
    void setUp() {
        mCalc = new Calculator();
    }

    @Test
    void addsTwoNumbers() {
        check(mCalc.add(2, 3) == 5, "2 + 3 should be 5");
    }

    @Test
    void subtractsWrongOnPurpose() {
        check(mCalc.subtract(5, 3) == 3, "5 - 3 should be 3");
    }

    @Test(expected = ArithmeticException.class)
    void divideByZeroThrows() {
        mCalc.divide(1, 0);
    }

    @Test
    void divideByZeroUnexpected() {
        mCalc.divide(1, 0);
    }

    void helper() {
        System.out.println("helper is not a test and must never be called by the runner");
    }

    static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
