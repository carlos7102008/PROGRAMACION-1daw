package Ejercicio_35;

public class Alumno {
    private String nombre;
    private int edad;
    private static int  numeroAlumnos = 0;

    public   Alumno (String nombre, int edad ) {
        this.nombre = nombre;
        this.edad = edad;
        numeroAlumnos++;
    }

    public static int  getNumeroAlumnos(){
        return numeroAlumnos;

    }
    public  String getNombre(){
        return nombre;
    }

}
