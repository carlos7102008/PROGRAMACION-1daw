package Ejercicio_32;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el primer numero: ");
        int num1 = scanner.nextInt();

        System.out.print("Introduce el segundo numero: ");
        int num2 = scanner.nextInt();

        System.out.println("¿" + num1 + " es par? " + UtilidadesMatematicas.esPar(num1));
        System.out.println("¿" + num2 + " es par? " + UtilidadesMatematicas.esPar(num2));

        System.out.println("¿" + num1 + " es positivo? " + UtilidadesMatematicas.esPositivo(num1));
        System.out.println("¿" + num2 + " es positivo? " + UtilidadesMatematicas.esPositivo(num2));

        System.out.println("¿" + num1 + " es multiplo de " + num2 + "? " + UtilidadesMatematicas.esMultiplo(num1, num2));
        System.out.println("¿" + num2 + " es multiplo de " + num1 + "? " + UtilidadesMatematicas.esMultiplo(num2, num1));

        System.out.println("El mayor entre " + num1 + " y " + num2 + " es: " + UtilidadesMatematicas.mayor(num1, num2));

    }
}
