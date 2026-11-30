public class Temperature {

    /** Returns the temperature in Fahrenheit. */
    public static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    /** Returns the Fahrenheit temperature rounded to the nearest int. Precondition: c >= 0 */
    public static int roundedFahrenheit(double c) {
        return (int) (celsiusToFahrenheit(c) + 0.5);
    }
}
