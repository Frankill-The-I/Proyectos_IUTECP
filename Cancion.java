public class Cancion {
    public String titulo;
    public String artista;
    public int duracion;
    public Cancion siguiente; 

    
    public Cancion(String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
        this.siguiente = null; 
    }

    
    @Override
    public String toString() {
        return titulo + " - " + artista + " (" + duracion + " seg)";
    }
}