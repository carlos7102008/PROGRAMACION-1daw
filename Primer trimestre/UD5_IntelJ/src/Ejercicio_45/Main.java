package Ejercicio_45;

public class Main {
    static void main() {
        DiaSemana dia = DiaSemana.SABADO;
        System.out.println("Dia seleccionado: " + dia);

        switch (dia){
            case SABADO, DOMINGO -> {
                System.out.println("Es fin de semana");

            }
            default -> {
                System.out.println("Es un dia entre semana");
            }

        }
    }


}
