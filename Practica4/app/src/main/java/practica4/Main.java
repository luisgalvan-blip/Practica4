package practica4;

/**
 * Clase principal que sirve como punto de entrada para ejecutar la aplicación.
 * Realiza pruebas de creación de películas y gestión del catálogo.
 * * @author Luis Galván
 */
public class Main {
    /**
     * Método principal (main) que inicializa el catálogo y muestra resultados en consola.
     * * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
    
        Pelicula p1 = new Pelicula("Gol","Danny Cannon",1998,"Deportes",118);
        Pelicula p2 = new Pelicula("John Wick 1","Chad Stahelski",2014,"Accion",101);
        Pelicula p3 = new Pelicula("Batman Begins","Christopher Nolan",2005,"Accion",140);
        
        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);
        catalogo.agregarPelicula(p3);
        
        System.out.println("Catalogo completo");
        System.out.println(catalogo.getPeliculas());
        
        System.out.println("Busqueda");
        System.out.println(catalogo.buscarPeliculaPorTitulo("Gol"));
    }
}
