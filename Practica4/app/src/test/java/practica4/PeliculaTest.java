package practica4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PeliculaTest {
    
    @Test
    public void testConstructor() {
        Pelicula pelicula = new Pelicula("Gol", "Danny Cannon", 1998, "Deportes", 118);
        
        assertEquals("Gol", pelicula.getTitulo());
        assertEquals("Danny Cannon", pelicula.getDirector());
        assertEquals(1998, pelicula.getAñoEstreno());
        assertEquals("Deportes", pelicula.getGenero());
        assertEquals(118, pelicula.getDuracion());
    }
    
    @Test
    public void testGetInformacion() {
        Pelicula pelicula = new Pelicula("John Wick 1", "Chad Stahelski", 2014, "Accion", 101);
        
        String infoEsperada = "Titulo: John Wick 1, Director: Chad Stahelski, Año: 2014, Género: Accion, Duración: 101 min";
        assertEquals(infoEsperada, pelicula.getInformacion());
    }
    
    @Test
    public void testEsClasica() {
        // Usando una película antigua y una moderna para validar la lógica > 25 años en 2026
        Pelicula peliculaClasica = new Pelicula("Casablanca", "Michael Curtiz", 1942, "Romance", 102);
        Pelicula peliculaNoClasica = new Pelicula("Inception", "Christopher Nolan", 2010, "Ciencia Ficción", 148);
        
        assertTrue(peliculaClasica.esClasica());
        assertFalse(peliculaNoClasica.esClasica());
    }
    
    @Test
    public void testToString() {
        Pelicula pelicula = new Pelicula("Matrix", "Hermanas Wachowski", 1999, "Ciencia Ficción", 136);
        
        // Verificamos que el reporte contenga los datos clave 
        assertTrue(pelicula.toString().contains("Matrix"));
        assertTrue(pelicula.toString().contains("1999"));
        assertTrue(pelicula.toString().contains("Es clásica?:"));
    }
}
