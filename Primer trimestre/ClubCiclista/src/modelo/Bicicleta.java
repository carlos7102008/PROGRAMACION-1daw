package modelo;

public class Bicicleta {

    private String marca;
    private String modelo;
    private TipoBicicleta tipo;
    private double peso;

    public Bicicleta(String marca, String modelo, TipoBicicleta tipo, double peso) {
        this.marca = marca;
        this.modelo = modelo;
        if (tipo != null) {
            this.tipo = tipo;
        } else {
            System.out.println("El tipo de bicicleta no puede ser nulo.");
        }
        if (peso > 0) {
            this.peso = peso;
        } else {
            System.out.println("El peso debe ser positivo.");
        }
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public TipoBicicleta getTipo() {
        return tipo;
    }

    public double getPeso() {
        return peso;
    }

    public void mostrarInformacion() {
        System.out.println("BICICLETA");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tipo: " + tipo.getEtiqueta());
        System.out.println("Peso: " + peso + " KG");
    }
}