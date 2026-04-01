/**
 * TemperatureConverter — Core Exercise
 *
 * Practice writing methods that take a parameter and return a value.
 * Complete each method, then run MethodsTest.java to check your work.
 */
public class TemperatureConverter {

    /**
     * Convert Celsius to Fahrenheit.
     * Formula: F = C * 9/5 + 32
     * Example: celsiusToFahrenheit(0) returns 32.0
     * Example: celsiusToFahrenheit(100) returns 212.0
     */
    public static double celsiusToFahrenheit(double celsius) {
        // TODO
        return 0.0;
    }

    /**
     * Convert Fahrenheit to Celsius.
     * Formula: C = (F - 32) * 5/9
     * Example: fahrenheitToCelsius(32) returns 0.0
     * Example: fahrenheitToCelsius(212) returns 100.0
     */
    public static double fahrenheitToCelsius(double fahrenheit) {
        // TODO
        return 0.0;
    }

    /**
     * Return true if the given Celsius temperature is below freezing (< 0).
     * Example: isBelowFreezing(-5) returns true
     * Example: isBelowFreezing(10) returns false
     */
    public static boolean isBelowFreezing(double celsius) {
        // TODO
        return false;
    }

    /**
     * Return a String describing the temperature category:
     *   celsius < 0   -> "Freezing"
     *   celsius < 15  -> "Cold"
     *   celsius < 25  -> "Comfortable"
     *   celsius >= 25 -> "Hot"
     * Example: getCategory(10) returns "Cold"
     */
    public static String getCategory(double celsius) {
        // TODO
        return "";
    }

    /**
     * Print a conversion table from startC to endC (inclusive), stepping by 10.
     * Each line: "[C]C = [F]F"
     * Example: printConversionTable(0, 30) prints:
     *   0C = 32.0F
     *   10C = 50.0F
     *   20C = 68.0F
     *   30C = 86.0F
     *
     * Hint: call celsiusToFahrenheit inside this method.
     */
    public static void printConversionTable(int startC, int endC) {
        // TODO
    }
}
