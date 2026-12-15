/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package modelo;

/**
 *
 * @author 15_1DAW
 */
public class Ciclista {
    private String nombre;
    private int edad;
    private Bicicleta bicicleta;
    private static int totalCiclista = 0;
    
    public Ciclista(String nombre, int edad, Bicicleta bicicleta){
    this.nombre = nombre;
    if (edad >= 16){
    this.edad = edad;
    }else {
        System.out.println("No tienes la edad para ser Ciclista");
    }
    
    if (bicicleta != null){
    this.bicicleta = bicicleta;
    }else{
        System.out.println("El ciclista tiene que tener una bici");
    }
    }
}
