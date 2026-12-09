package Ejercicio_31;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce la temperatura en grados Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = ConversorTemperaturas.celsiusAFahrenheit(celsius);
        double kelvin = ConversorTemperaturas.celsiusAKelvin(celsius);

        System.out.printf("Equivalencia en Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Equivalencia en Kelvin: %.2f K%n", kelvin);

        scanner.close();
    }
}