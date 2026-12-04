/**
 * Temperature conversion formulas.
 * Kept separate from the console menu so they can be unit tested on their own.
 */
public final class TemperatureConverter {

    public static final double KELVIN_OFFSET = 273.15;
    public static final double ABSOLUTE_ZERO_CELSIUS = -KELVIN_OFFSET;
    public static final double ABSOLUTE_ZERO_FAHRENHEIT = -459.67;

    private static final double FAHRENHEIT_DEGREES_PER_CELSIUS_DEGREE = 9.0 / 5.0;
    private static final double WATER_FREEZING_POINT_FAHRENHEIT = 32.0;

    private TemperatureConverter() {
        // Utility class, so it should never be instantiated.
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return celsius * FAHRENHEIT_DEGREES_PER_CELSIUS_DEGREE + WATER_FREEZING_POINT_FAHRENHEIT;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - WATER_FREEZING_POINT_FAHRENHEIT) / FAHRENHEIT_DEGREES_PER_CELSIUS_DEGREE;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }
}
