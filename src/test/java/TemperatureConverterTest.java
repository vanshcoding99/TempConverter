import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemperatureConverterTest {

    private static final double TOLERANCE = 0.001;

    // ---------- Celsius to Fahrenheit ----------

    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(200.0, TemperatureConverter.convertCelsiusToFahrenheit(100.0), TOLERANCE);
    }

    @Test
    void convertsFreezingPointToFahrenheit() {
        assertEquals(32.0, TemperatureConverter.convertCelsiusToFahrenheit(0.0), TOLERANCE);
    }

    @Test
    void convertsBodyTemperatureToFahrenheit() {
        assertEquals(98.6, TemperatureConverter.convertCelsiusToFahrenheit(37.0), TOLERANCE);
    }

    @Test
    void convertsNegativeCelsiusToFahrenheit() {
        assertEquals(14.0, TemperatureConverter.convertCelsiusToFahrenheit(-10.0), TOLERANCE);
    }

    // ---------- Fahrenheit to Celsius ----------

    @Test
    void convertsBoilingPointToCelsius() {
        assertEquals(100.0, TemperatureConverter.convertFahrenheitToCelsius(212.0), TOLERANCE);
    }

    @Test
    void convertsFreezingPointToCelsius() {
        assertEquals(0.0, TemperatureConverter.convertFahrenheitToCelsius(32.0), TOLERANCE);
    }

    @Test
    void convertsZeroFahrenheitToNegativeCelsius() {
        assertEquals(-17.778, TemperatureConverter.convertFahrenheitToCelsius(0.0), TOLERANCE);
    }

    // ---------- Celsius to Kelvin ----------

    @Test
    void convertsFreezingPointToKelvin() {
        assertEquals(273.15, TemperatureConverter.convertCelsiusToKelvin(0.0), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToKelvin() {
        assertEquals(373.15, TemperatureConverter.convertCelsiusToKelvin(100.0), TOLERANCE);
    }

    @Test
    void convertsNegativeCelsiusToKelvin() {
        assertEquals(253.15, TemperatureConverter.convertCelsiusToKelvin(-20.0), TOLERANCE);
    }

    // ---------- Edge cases (bonus) ----------

    @Test
    void minusFortyIsTheSameInCelsiusAndFahrenheit() {
        assertEquals(-40.0, TemperatureConverter.convertCelsiusToFahrenheit(-40.0), TOLERANCE);
    }

    @Test
    void minusFortyFahrenheitIsMinusFortyCelsius() {
        assertEquals(-40.0, TemperatureConverter.convertFahrenheitToCelsius(-40.0), TOLERANCE);
    }

    @Test
    void absoluteZeroCelsiusIsZeroKelvin() {
        assertEquals(0.0, TemperatureConverter.convertCelsiusToKelvin(-273.15), TOLERANCE);
    }

    @Test
    void absoluteZeroCelsiusInFahrenheit() {
        assertEquals(-459.67, TemperatureConverter.convertCelsiusToFahrenheit(-273.15), TOLERANCE);
    }

    @Test
    void absoluteZeroFahrenheitInCelsius() {
        assertEquals(-273.15, TemperatureConverter.convertFahrenheitToCelsius(-459.67), TOLERANCE);
    }

    @Test
    void convertingCelsiusToFahrenheitAndBackGivesTheOriginalValue() {
        double original = 23.5;
        double roundTrip = TemperatureConverter.convertFahrenheitToCelsius(
                TemperatureConverter.convertCelsiusToFahrenheit(original));
        assertEquals(original, roundTrip, TOLERANCE);
    }
}
