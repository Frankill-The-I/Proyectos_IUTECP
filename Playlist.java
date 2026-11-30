public class Playlist {
    private Cancion cabeza; // El punto de entrada de nuestra lista enlazada

    // Constructor: la playlist nace vacía
    public Playlist() {
        this.cabeza = null;
    }

    // 1. Método para insertar una canción al inicio de la lista
    public void insertarAlInicio(String titulo, String artista, int duracion) {
        Cancion nuevaCancion = new Cancion(titulo, artista, duracion);
        nuevaCancion.siguiente = cabeza; // El nuevo apunta al que era el primero
        cabeza = nuevaCancion;           // La cabeza ahora es el nuevo
    }

    // 2. Método para recorrer y mostrar toda la playlist
    public void mostrarPlaylist() {
        if (cabeza == null) {
            System.out.println("La playlist está vacía.");
            return;
        }
        
        System.out.println("--- MI PLAYLIST ---");
        Cancion actual = cabeza;
        int contador = 1;
        while (actual != null) {
            System.out.println(contador + ". " + actual.toString());
            actual = actual.siguiente; // Avanzamos al siguiente nodo
            contador++;
        }
        System.out.println("-------------------");
    }

    // 3. Método para eliminar una canción por coincidencia de nombre
    public void eliminarCancion(String tituloBuscado) {
        if (cabeza == null) {
            System.out.println("La playlist está vacía.");
            return;
        }

        // Caso A: La canción a eliminar está justo en la cabeza
        if (cabeza.titulo.equalsIgnoreCase(tituloBuscado)) {
            cabeza = cabeza.siguiente; // Movemos la cabeza al siguiente
            System.out.println("Canción '" + tituloBuscado + "' eliminada con éxito.");
            return;
        }

        // Caso B: La canción está en el medio o al final
        Cancion actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.titulo.equalsIgnoreCase(tituloBuscado)) {
            actual = actual.siguiente;
        }

        if (actual.siguiente != null) {
            // Saltamos el nodo que queremos eliminar
            actual.siguiente = actual.siguiente.siguiente;
            System.out.println("Canción '" + tituloBuscado + "' eliminada con éxito.");
        } else {
            System.out.println("No se encontró ninguna canción con el título: " + tituloBuscado);
        }
    }

    // Método principal (Main) para ejecutar y probar el funcionamiento
    public static void main(String[] args) {
        Playlist miPlaylist = new Playlist();

        // Agregamos canciones
        miPlaylist.insertarAlInicio("Blinding Lights", "The Weeknd", 200);
        miPlaylist.insertarAlInicio("Despacito", "Luis Fonsi", 240);
        miPlaylist.insertarAlInicio("Shape of You", "Ed Sheeran", 233);

        // Mostramos la playlist inicial
        miPlaylist.mostrarPlaylist();

        // Eliminamos una canción por coincidencia de nombre
        System.out.println("\nBuscando y eliminando 'Despacito'...");
        miPlaylist.eliminarCancion("Despacito");

        // Mostramos la playlist actualizada
        System.out.println();
        miPlaylist.mostrarPlaylist();
    }
}