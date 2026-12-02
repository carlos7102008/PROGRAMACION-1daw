/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejercicio22;

/**
 *
 * @author USUARIO
 */
public class Coche {

    String marca;
    String modelo;
    int velocidad;

    public Coche() {
        marca = "Desconocida";
        modelo = "Sin modelo";
        velocidad = 0;

    }

    public Coche(String marca, String modelo, int velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        velocidad = 0;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Velocidad: " + velocidad);
    }
}
