package gestionacademica.modelo;

public class Alumno {
    private String nombre;
    private double nota = 0;

    public Alumno (String nombre, double nota){
        this.nombre = nombre;
        this.nota = nota;
    }
    public String getNombre(){
        return nombre;
    }
    public double getNota(){
        return nota;
    }

    public void mostrarInformacion(){
        System.out.println(" nombre:" + nombre + "nota: " + nota);

    }
}
