/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejercicio7;

/**
 *
 * @author 15_1DAW
 */
public class Temperatura {
    //Atributos
        int celcius;
        int unidad;
    //Metodos
        void mostrarTemperatura(){
            System.out.println(celcius + unidad);
        }
        boolean esTemperaturaNegativa(){
           return celcius < 0;
        }
        double convertirAFahrenheir(){
            return (celcius * 9/5) + 32;
        }
}
