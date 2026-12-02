/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejericcio17;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author USUARIO
 */

    public class Ejercicio17 {

        public static void main(String[] args) {
            Scanner teclado = new Scanner(System.in);

            System.out.print("Introduce tu nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Introduce un número máximo: ");
            int maximo = teclado.nextInt();

            Random aleatorio = new Random();

            int numeroGenerado = aleatorio.nextInt(maximo + 1);

            System.out.println("Hola " + nombre + ", el número aleatorio generado es: " + numeroGenerado);

        }
    }

