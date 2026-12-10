package Ejercicio_35;

public class Main {

    static void main() {
        Alumno alumno1 = new Alumno("Maria", 56);
        Alumno alumno2 = new Alumno("Juan", 12);
        Alumno alumno3 = new Alumno("Fran", 74 );

        System.out.println(alumno1.getNombre());
        System.out.println(alumno2.getNombre());
        System.out.println(alumno3.getNombre());

        System.out.println("Total de alumnos" + Alumno.getNumeroAlumnos());
    }

}
