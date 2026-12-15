/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package modelo;

/**
 *
 * @author 15_1DAW
 */
public enum TipoBicicleta {
    
    CARRETERA("Carretera"),
    MONTANA("Montaña"),
    GRAVEL("gravel");

    private final String etiqueta;

    TipoBicicleta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
