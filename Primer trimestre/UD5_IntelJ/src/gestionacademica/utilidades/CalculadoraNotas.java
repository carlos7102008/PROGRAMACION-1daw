package gestionacademica.utilidades;

public class CalculadoraNotas {
    public static boolean esAprobado(double nota){
        if(nota >= 5){
        return true;}
        else {return false;}
    }
    public static double calcularMedia(double nota1 ,double nota2){
        double media = nota1 + nota2 /2;
        return media;
    }

}
