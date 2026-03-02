package practica4;

import java.util.ArrayList;

/**
 * Clase que gestiona una colección de objetos Pelicula.
 * Permite el almacenamiento, búsqueda y conteo de los elementos del catálogo.
 * * @author Luis Galván
 * @version 1.0
 */
public class Catalogo {
    private ArrayList<Pelicula> peliculas;
    
    /**
     * Constructor que inicializa el catálogo con una lista vacía.
     */
    public Catalogo(){
        this.peliculas = new ArrayList<>();   
    }
    
    /**
     * Añade una nueva película al catálogo siempre que no sea nula.
     * * @param pelicula El objeto Pelicula a agregar.
     */
    public void agregarPelicula(Pelicula pelicula){
        if (pelicula != null) {
            peliculas.add(pelicula);
        }
    }
    
    /**
     * Obtiene una representación textual de todas las películas en el catálogo.
     * * @return String con la lista de películas o un mensaje si está vacío.
     */
    public String getPeliculas(){
        if(peliculas.isEmpty()){
            return "El catálogo está vacío";
        }
        
        StringBuilder resultado = new StringBuilder();
        for(Pelicula p : peliculas){
            resultado.append(p.toString()).append("\n");
        }
        return resultado.toString();
    }
    
    /**
     * Busca una película por su título exacto (ignorando mayúsculas/minúsculas).
     * * @param titulo El nombre de la película a buscar.
     * @return Los datos de la película encontrada o un mensaje de error si no existe.
     */
    public String buscarPeliculaPorTitulo(String titulo){
        for(Pelicula p : peliculas){
            if(p.getTitulo().equalsIgnoreCase(titulo)){
                return p.toString();
            }
        }
        return "No se encontró la película con título: " + titulo;
    }
    
    /**
     * Devuelve la cantidad total de películas registradas.
     * * @return Entero con el tamaño de la lista.
     */
    public int getNumeroPeliculas(){
        return peliculas.size();
    }
    
    /**
     * Método delegado que devuelve el contenido del catálogo.
     * * @return String con el listado completo.
     */
    @Override
    public String toString(){
        return getPeliculas();
    }
}
