/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejercicio19;

/**
 *
 * @author 15_1DAW
 */
public class Persona {
    String nombre;
    int edad;
    
    public Persona(String nombre, int edad){
    this.nombre = nombre;
    this.edad = edad;
    }
    
    void mostrardatos() {
        System.out.println(nombre + edad);
    }
}
