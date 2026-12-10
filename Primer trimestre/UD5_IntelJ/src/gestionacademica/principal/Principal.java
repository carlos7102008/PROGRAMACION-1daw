package gestionacademica.principal;

import Ejercicio_30.Calculadora;
import gestionacademica.modelo.Alumno;

import gestionacademica.utilidades.CalculadoraNotas;

public class Principal {
    static void main() {


        Alumno alumno1 = new Alumno("Juan", 2.1);
        Alumno alumno2 = new Alumno("Maria", 1.9);
        Alumno alumno3 = new Alumno("Jose", 6.5);



        System.out.println("Nombre: " + alumno1.getNombre() + " | Nota: " + alumno1.getNota() + " | Aprobado: " + CalculadoraNotas.esAprobado(alumno1.getNota()));
        System.out.println("Nombre: " + alumno2.getNombre() + " | Nota: " + alumno2.getNota() + " | Aprobado: " + CalculadoraNotas.esAprobado(alumno2.getNota()));
        System.out.println("Nombre: " + alumno3.getNombre() + " | Nota: " + alumno3.getNota() + " | Aprobado: " + CalculadoraNotas.esAprobado(alumno3.getNota()));

        double media = CalculadoraNotas.calcularMedia(alumno1.getNota(), alumno2.getNota());

    }
}
