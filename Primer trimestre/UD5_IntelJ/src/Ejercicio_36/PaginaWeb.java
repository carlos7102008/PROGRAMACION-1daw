package Ejercicio_36;

public class PaginaWeb {
    private String titulo;
    private static int visitas = 0;

    public PaginaWeb(String titulo){
    this.titulo = titulo;
    }
    public void visitar(){
        visitas++;
    }

    public static int getVisitas(){
        return visitas;
    }
}
