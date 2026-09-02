package utility;

public final class MathUtils {

    public static final double PI = 3.14159265359;
    public static final double E = 2.71828182846;

    private MathUtils() {
        // Prevents object creation
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double sub(double a, double b) {
        return a - b;
    }

    public static double mul(double a, double b) {
        return a * b;
    }

    public static double div(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a / b;
    }

    public static double square(double a) {
        return a * a;
    }
}
