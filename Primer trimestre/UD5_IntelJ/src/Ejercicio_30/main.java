package Ejercicio_30;

public class main {
    public static void main(String[] args) {
        int suma = Calculadora.sumar(10, 5);
        int resta = Calculadora.restar(10, 5);
        int multiplicar = Calculadora.multiplicar(10, 5);
        double division = Calculadora.dividir(10.0, 4.0);

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicar);
        System.out.println("División: " + division);

        System.out.println("--- Prueba división entre cero ---");
        double divisionPorCero = Calculadora.dividir(10.0, 0.0);
        System.out.println("Resultado devuelto: " + divisionPorCero);


    }
}
