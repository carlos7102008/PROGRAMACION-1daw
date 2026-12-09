/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UD5.Ejercicio27;

/**
 *
 * @author USUARIO
 */
public class CuentaBancaria {

    private String titular;
    private double saldo;

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        if (saldo > 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0.0;
        }
    }

    public void ingresar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede ingresar cantidades iguales o menores a 0");
            return;
        }
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede retirar cantidades iguales o menores a 0");
            return;
        }
        if (cantidad > saldo) {
            System.out.println("No tienes saldo suficiente");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Titular: " + titular + " | Saldo actual: " + saldo);
    }
}
