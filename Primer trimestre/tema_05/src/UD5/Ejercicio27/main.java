/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejercicio27;

/**
 *
 * @author USUARIO
 */
public class main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Carlos", 500.0);
        cuenta.mostrarInformacion();

        // Ingreso válido
        cuenta.ingresar(150.0);

        // Ingresos inválidos
        cuenta.ingresar(0.0); // no se puede ingresar  0€
        cuenta.ingresar(-25.0); // no se puede ingresar numeros negativos

        // Retirada válida
        cuenta.retirar(200.0); 

        // Retiradas inválidas
        cuenta.retirar(0.0); // no puedes retirar 0€
        cuenta.retirar(-10.0); // no puedes retirar numeros negativos
        cuenta.retirar(1000.0); // te falta saldo

        cuenta.mostrarInformacion();
    }
}
