package practica4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CatalogoTest {

    @Test
    public void testAgregarPelicula() {
        Catalogo catalogo = new Catalogo();
        Pelicula pelicula = new Pelicula("Gol","Danny Cannon",1998,"Deportes",118);

        catalogo.agregarPelicula(pelicula);

        assertEquals(1, catalogo.getNumeroPeliculas());
    }

    @Test
    public void testGetPeliculas() {
        Catalogo catalogo = new Catalogo();
        Pelicula pelicula1 = new Pelicula("Gol","Danny Cannon",1998,"Deportes",118);
        Pelicula pelicula2 = new Pelicula("John Wick 1","Chad Stahelski",2014,"Accion",101);

        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        String resultado = catalogo.getPeliculas();

        assertTrue(resultado.contains("Gol"));
        assertTrue(resultado.contains("John Wick 1"));
    }

    @Test
    public void testBuscarPeliculaPorTitulo() {
        Catalogo catalogo = new Catalogo();
        Pelicula pelicula = new Pelicula("John Wick 1","Chad Stahelski",2014,"Accion",101);

        catalogo.agregarPelicula(pelicula);

        String resultado = catalogo.buscarPeliculaPorTitulo("John Wick 1");

        assertTrue(resultado.contains("John Wick 1"));
    }

    @Test
    public void testBuscarPeliculaPorTituloNoExistente() {
        Catalogo catalogo = new Catalogo();
        Pelicula pelicula = new Pelicula("Gol","Danny Cannon",1998,"Deportes",118);

        catalogo.agregarPelicula(pelicula);

        String resultado = catalogo.buscarPeliculaPorTitulo("Batman Begins");

        assertEquals("No se encontró la película con título: Batman Begins", resultado);
    }

    @Test
    public void testCatalogoVacio() {
        Catalogo catalogo = new Catalogo();

        String resultado = catalogo.getPeliculas();

        assertEquals("El catálogo está vacío", resultado);
    }
}