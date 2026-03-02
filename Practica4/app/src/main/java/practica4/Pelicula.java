package practica4;

/**
 * Representa una película con sus atributos básicos como título, director y duración.
 * Permite determinar si una película es considerada clásica según su año de estreno.
 * * @author Luis Galván
 * @version 1.0
 */
public class Pelicula {
    private String titulo;
    private String director;
    private int añoEstreno;
    private String genero;
    private int duracion;
   
    /**
     * Constructor para crear una nueva instancia de Pelicula.
     * * @param titulo Nombre de la película.
     * @param director Persona que dirigió la cinta.
     * @param añoEstreno Año en que se lanzó la película.
     * @param genero Categoría cinematográfica (Acción, Drama, etc.).
     * @param duracion Tiempo de duración en minutos.
     */
    public Pelicula(String titulo, String director, int añoEstreno, String genero, int duracion){
        this.titulo = titulo;
        this.director = director;
        this.añoEstreno = añoEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }

    /**
     * Genera una cadena con toda la información técnica de la película.
     * * @return String con título, director, año, género y duración.
     */
    public String getInformacion(){
        return "Titulo: " + titulo +
               ", Director: " + director +
               ", Año: " + añoEstreno +
               ", Género: " + genero +
               ", Duración: " + duracion + " min";
    }

    /**
     * Evalúa si la película tiene más de 25 años de antigüedad respecto al año 2026.
     * * @return true si la película es clásica, false en caso contrario.
     */
    public boolean esClasica(){
        int añoActual = 2026; 
        return (añoActual - añoEstreno) > 25;
    }

    /**
     * Devuelve una representación en texto de la película, incluyendo si es clásica.
     * * @return Cadena de texto formateada con los datos de la película.
     */
    @Override
    public String toString(){
        return getInformacion() +
               "\nEs clásica?: " + (esClasica() ? "Si" : "No") +
               "\n";
    }

    /** @return El título de la película. */
    public String getTitulo() { return titulo; }
    /** @return El director de la película. */
    public String getDirector() { return director; }
    /** @return El año de estreno. */
    public int getAñoEstreno() { return añoEstreno; }
    /** @return El género de la película. */
    public String getGenero() { return genero; }
    /** @return La duración en minutos. */
    public int getDuracion() { return duracion; }
}
