import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.DoubleUnaryOperator;

/**
 * Console application that converts temperatures between Celsius, Fahrenheit and Kelvin.
 * Shows a menu, reads the user's choice and temperature, prints the result,
 * and repeats until the user chooses to exit.
 */
public class TempConvProgram {

    private static final int CELSIUS_TO_FAHRENHEIT = 1;
    private static final int FAHRENHEIT_TO_CELSIUS = 2;
    private static final int CELSIUS_TO_KELVIN = 3;
    private static final int EXIT = 4;

    private static final String CELSIUS = "Celsius";
    private static final String FAHRENHEIT = "Fahrenheit";
    private static final String KELVIN = "Kelvin";

    private static final String MENU = """

            ===== Temperature Converter =====
            1. Celsius to Fahrenheit
            2. Fahrenheit to Celsius
            3. Celsius to Kelvin
            4. Exit""";
    private static final String MENU_CHOICE_PROMPT = "Choose an option (1-4): ";
    private static final String TEMPERATURE_PROMPT = "Enter the temperature in %s: ";
    private static final String RESULT_FORMAT = "%.2f %s = %.2f %s%n";
    private static final String INVALID_CHOICE_MESSAGE = "Invalid choice. Please enter a number between 1 and 4.";
    private static final String INVALID_NUMBER_MESSAGE = "Invalid input. Please enter a number, for example 25 or -10.5.";
    private static final String BELOW_ABSOLUTE_ZERO_MESSAGE =
            "That temperature is below absolute zero (%.2f %s). Please enter a higher value.%n";
    private static final String GOODBYE_MESSAGE = "Goodbye!";

    private final Scanner scanner;

    public TempConvProgram(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new TempConvProgram(scanner).run();
        } catch (NoSuchElementException endOfInput) {
            // Input was closed (for example Ctrl+D), so exit cleanly instead of crashing.
            System.out.println();
            System.out.println(GOODBYE_MESSAGE);
        }
    }

    public void run() {
        int userChoice;
        do {
            System.out.println(MENU);
            userChoice = readMenuChoice();
            handleMenuChoice(userChoice);
        } while (userChoice != EXIT);
    }

    private void handleMenuChoice(int userChoice) {
        switch (userChoice) {
            case CELSIUS_TO_FAHRENHEIT -> convertAndPrint(CELSIUS, FAHRENHEIT,
                    TemperatureConverter.ABSOLUTE_ZERO_CELSIUS, TemperatureConverter::convertCelsiusToFahrenheit);
            case FAHRENHEIT_TO_CELSIUS -> convertAndPrint(FAHRENHEIT, CELSIUS,
                    TemperatureConverter.ABSOLUTE_ZERO_FAHRENHEIT, TemperatureConverter::convertFahrenheitToCelsius);
            case CELSIUS_TO_KELVIN -> convertAndPrint(CELSIUS, KELVIN,
                    TemperatureConverter.ABSOLUTE_ZERO_CELSIUS, TemperatureConverter::convertCelsiusToKelvin);
            case EXIT -> System.out.println(GOODBYE_MESSAGE);
            default -> System.out.println(INVALID_CHOICE_MESSAGE);
        }
    }

    private void convertAndPrint(String fromUnit, String toUnit, double absoluteZero,
                                 DoubleUnaryOperator conversion) {
        double temperature = readTemperature(fromUnit, absoluteZero);
        double result = conversion.applyAsDouble(temperature);
        System.out.printf(RESULT_FORMAT, temperature, fromUnit, result, toUnit);
    }

    private int readMenuChoice() {
        while (true) {
            System.out.print(MENU_CHOICE_PROMPT);
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= CELSIUS_TO_FAHRENHEIT && choice <= EXIT) {
                    return choice;
                }
            } catch (NumberFormatException notAWholeNumber) {
                // Handled below with the same message as an out-of-range number.
            }
            System.out.println(INVALID_CHOICE_MESSAGE);
        }
    }

    private double readTemperature(String unit, double absoluteZero) {
        while (true) {
            System.out.printf(TEMPERATURE_PROMPT, unit);
            String input = scanner.nextLine().trim();
            try {
                double temperature = Double.parseDouble(input);
                // Negative values are valid (e.g. -10 C); only values below absolute zero are impossible.
                if (Double.isFinite(temperature) && temperature >= absoluteZero) {
                    return temperature;
                }
                if (Double.isFinite(temperature)) {
                    System.out.printf(BELOW_ABSOLUTE_ZERO_MESSAGE, absoluteZero, unit);
                    continue;
                }
            } catch (NumberFormatException notANumber) {
                // Handled below.
            }
            System.out.println(INVALID_NUMBER_MESSAGE);
        }
    }
}
