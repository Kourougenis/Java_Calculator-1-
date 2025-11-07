public class CalculatorEngine {

    public static double parse(String s) throws CalculationException {
        if (s == null) throw new CalculationException("empty input");
        String t = s.trim();
        if (t.isEmpty()) throw new CalculationException("empty input");
        try {
            double v = Double.parseDouble(t);
            if (!Double.isFinite(v)) throw new CalculationException("non-finite number");
            return v;
        } catch (NumberFormatException ex) {
            throw new CalculationException("invalid number");
        }
    }

    private static void checkFinite(double v) throws CalculationException {
        if (!Double.isFinite(v)) throw new CalculationException("result not finite");
    }

    public static double add(double a, double b) throws CalculationException {
        double r = a + b;
        checkFinite(r);
        return r;
    }

    public static double subtract(double a, double b) throws CalculationException {
        double r = a - b;
        checkFinite(r);
        return r;
    }

    public static double multiply(double a, double b) throws CalculationException {
        double r = a * b;
        checkFinite(r);
        return r;
    }

    public static double divide(double a, double b) throws CalculationException {
        if (b == 0.0) throw new CalculationException("division by zero");
        double r = a / b;
        checkFinite(r);
        return r;
    }

    public static double pow(double a, double b) throws CalculationException {
        double r = Math.pow(a, b);
        if (Double.isNaN(r)) throw new CalculationException("result is NaN");
        checkFinite(r);
        return r;
    }

    public static double sqrt(double a) throws CalculationException {
        if (a < 0) throw new CalculationException("sqrt domain (negative)");
        double r = Math.sqrt(a);
        checkFinite(r);
        return r;
    }

    // log base 10
    public static double log10(double a) throws CalculationException {
        if (a <= 0) throw new CalculationException("log domain (<= 0)");
        double r = Math.log10(a);
        checkFinite(r);
        return r;
    }

    // degree-based trig (the GUI used degrees previously)
    public static double sin(double deg) throws CalculationException {
        double r = Math.sin(Math.toRadians(deg));
        checkFinite(r);
        return r;
    }

    public static double cos(double deg) throws CalculationException {
        double r = Math.cos(Math.toRadians(deg));
        checkFinite(r);
        return r;
    }

    public static double tan(double deg) throws CalculationException {
        double rad = Math.toRadians(deg);
        double cos = Math.cos(rad);
        if (Math.abs(cos) < 1e-15) throw new CalculationException("tan undefined at this angle");
        double r = Math.tan(rad);
        checkFinite(r);
        return r;
    }

    public static double negate(double a) throws CalculationException {
        double r = -a;
        checkFinite(r);
        return r;
    }

}
