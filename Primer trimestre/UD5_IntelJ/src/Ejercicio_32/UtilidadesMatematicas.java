package Ejercicio_32;

public class UtilidadesMatematicas {
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static boolean esPositivo(int numero) {
        return numero > 0;
    }

    public static boolean esMultiplo(int numero, int divisor) {
        if (divisor == 0) {
            return false;
        }
        return numero % divisor == 0;
    }

    public static int mayor(int a, int b) {
        return (a >= b) ? a : b;
    }
}
