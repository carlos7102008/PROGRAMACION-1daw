/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package UD5.ejemplos;

/**
 *
 * @author 15_1DAW
 */
public class CuentaBancaria_main {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        CuentaBancaria cuenta = new CuentaBancaria("mario", 500);
        CuentaBancaria cuenta2 = new CuentaBancaria();

        cuenta.ingresar(100);
        cuenta.mostrarSaldo();

        cuenta2.titular = "fran";
        cuenta2.saldo = 4;
        cuenta2.ingresar(100);
        cuenta2.mostrarSaldo();

    }
}
