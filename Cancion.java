public class Cancion {
    public String titulo;
    public String artista;
    public int duracion;
    public Cancion siguiente; // Puntero al siguiente nodo

    // Constructor para inicializar una nueva canción
    public Cancion(String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
        this.siguiente = null; // Al crearse, no apunta a nadie
    }

    // Método para formatear la impresión de la canción de manera limpia
    @Override
    public String toString() {
        return titulo + " - " + artista + " (" + duracion + " seg)";
    }
}