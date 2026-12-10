package Ejercicio_36;

public class main {
    static void main() {
        PaginaWeb pagina1 = new PaginaWeb("PAGINA 1");
        PaginaWeb pagina2 = new PaginaWeb("PAGINA 2");
        PaginaWeb pagina3 = new PaginaWeb("PAGINA 3");

        pagina1.visitar();
        pagina1.visitar();

        pagina2.visitar();
        pagina2.visitar();

        pagina3.visitar();
        pagina3.visitar();
        pagina3.visitar();

        System.out.println("Total de vistas pagina " + PaginaWeb.getVisitas() );

    }
}
