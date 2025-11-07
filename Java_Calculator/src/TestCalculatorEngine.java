public class TestCalculatorEngine {
    private static int failures = 0;

    private static void assertEquals(double expected, double actual, double tol, String msg) {
        if (Double.isFinite(expected) && Math.abs(expected - actual) <= tol) return;
        System.out.println("FAIL: " + msg + " expected=" + expected + " actual=" + actual);
        failures++;
    }

    private static void expectException(Runnable r, String msg) {
        try {
            r.run();
            System.out.println("FAIL (no exception): " + msg);
            failures++;
        } catch (Throwable t) {
            // success
        }
    }

    public static void main(String[] args) {
        try {
            assertEquals(5.0, CalculatorEngine.add(2,3), 1e-12, "add 2+3");
            assertEquals(2.0, CalculatorEngine.divide(6,3), 1e-12, "6/3");
            expectException(() -> { try { CalculatorEngine.divide(1,0); } catch (CalculationException e) { throw new RuntimeException(e); } }, "divide by zero");
            expectException(() -> { try { CalculatorEngine.log10(-1); } catch (CalculationException e) { throw new RuntimeException(e); } }, "log negative");
            expectException(() -> { try { CalculatorEngine.sqrt(-4); } catch (CalculationException e) { throw new RuntimeException(e); } }, "sqrt negative");
            assertEquals(1.0, CalculatorEngine.sin(90), 1e-12, "sin 90 deg");
            assertEquals(0.0, CalculatorEngine.cos(90), 1e-12, "cos 90 deg");
            assertEquals(-2.0, CalculatorEngine.negate(2.0), 1e-12, "negate");

            // parse tests
            try {
                double v = CalculatorEngine.parse("  3.14 ");
                assertEquals(3.14, v, 1e-12, "parse 3.14");
            } catch (CalculationException e) {
                System.out.println("FAIL parse: " + e.getMessage()); failures++;
            }
            try {
                CalculatorEngine.parse("");
                System.out.println("FAIL: expected parse empty to throw"); failures++;
            } catch (CalculationException e) {
                // ok
            }

        } catch (Exception e) {
            System.out.println("Unexpected error during tests: " + e.getMessage());
            failures++;
        }

        if (failures == 0) System.out.println("All tests passed"); else System.out.println(failures + " tests failed");
    }
}
