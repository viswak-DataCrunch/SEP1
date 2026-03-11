package com.sep1;

public class Main {

    public static void main(String[] args) {
        TemperatureConverter converter = new TemperatureConverter();

        System.out.println("=== Temperature Converter ===");
        System.out.println();

        // Fahrenheit to Celsius
        double fahrenheit = 98.6;
        System.out.printf("%.2f°F = %.2f°C%n", fahrenheit, converter.fahrenheitToCelsius(fahrenheit));

        // Celsius to Fahrenheit
        double celsius = 100.0;
        System.out.printf("%.2f°C = %.2f°F%n", celsius, converter.celsiusToFahrenheit(celsius));

        // Kelvin to Celsius
        double kelvin = 300.0;
        System.out.printf("%.2f K = %.2f°C%n", kelvin, converter.kelvinToCelsius(kelvin));

        // Extreme temperature check
        double[] temps = {-50, -40, 25, 50, 60};
        System.out.println();
        System.out.println("Extreme temperature check:");
        for (double temp : temps) {
            System.out.printf("  %.0f°C -> %s%n", temp, converter.isExtremeTemperature(temp) ? "EXTREME" : "Normal");
        }
    }
}
