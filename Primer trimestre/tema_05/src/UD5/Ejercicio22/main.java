/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejercicio22;

/**
 *
 * @author USUARIO
 */
public class main {
    public static void main(String[] args) {
        Coche coche1 = new Coche();
        Coche coche2 = new Coche("cube" , "stereo" , 25);
        Coche coche3 = new Coche( "peugeot" , "206", 40);
        
       coche1.mostrarInformacion();
       coche2.mostrarInformacion();
       coche3.mostrarInformacion();
    }
    
}
