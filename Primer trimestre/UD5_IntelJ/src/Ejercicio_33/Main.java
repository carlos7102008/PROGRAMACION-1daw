package Ejercicio_33;

public class Main {

    public static void main(String[] args) {
        Rectangulo rectangulo1 = new Rectangulo(5.0, 3.0);
        Rectangulo rectangulo2 = new Rectangulo(8.5, 4.0);

        System.out.printf("Rectangulo 1 -> Area: %.2f | Perimetro: %.2f%n",
                rectangulo1.calcularArea(), rectangulo1.calcularPerimetro());

        System.out.printf("Rectangulo 2 -> Area: %.2f | Perimetro: %.2f%n",
                rectangulo2.calcularArea(), rectangulo2.calcularPerimetro());

        double areaDirecta = Rectangulo.calcularArea(10.0, 2.5);
        System.out.printf("Area calculada con metodo estatico (10.0 x 2.5): %.2f%n", areaDirecta);
    }
}