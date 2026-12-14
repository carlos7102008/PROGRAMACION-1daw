package Ejercicio_46;

import java.util.Scanner;
public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione el color del semaforo");
        System.out.println("1 - ROJO");
        System.out.println("2 - AMARILLO");
        System.out.println("3 - VERDE");
        System.out.println("Elije una opcion (1 al 3)");
        int opcion = sc.nextInt();

        ColorSemaforo seleccion = ColorSemaforo.desdeCodigo(opcion);

        if (seleccion != null) {
            System.out.println("Color seleccionado: " + seleccion );
            System.out.println("Que hacer :"  + seleccion.getAccion() );
        }else {
            System.out.println("opcion no valida.");}

    }
    }


