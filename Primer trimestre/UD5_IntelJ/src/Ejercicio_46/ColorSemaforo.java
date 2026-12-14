package Ejercicio_46;

public enum ColorSemaforo {
    ROJO(1, "detenerse"),
    AMARILLO(2, "precaucion"),
    VERDE (3, "continuar");

    public final int codigo;
    public final String accion;

    ColorSemaforo(int codigo, String accion){
        this.codigo = codigo;
        this.accion = accion;
    }

    public int getCodigo(){
    return codigo;
    }

    public String getAccion(){
        return accion;
    }

    public static ColorSemaforo desdeCodigo(int codigo){
        for (ColorSemaforo color : values()){
            if (color.codigo == codigo){
                return color;
            }
        }
        return null;
    }
}