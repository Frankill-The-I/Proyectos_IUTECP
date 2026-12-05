public class Playlist {
    private Cancion cabeza; 
    public Playlist() {
        this.cabeza = null;
    }

    public void insertarAlInicio(String titulo, String artista, int duracion) {
        Cancion nuevaCancion = new Cancion(titulo, artista, duracion);
        nuevaCancion.siguiente = cabeza; 
        cabeza = nuevaCancion;           
    }

    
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
            actual = actual.siguiente; 
            contador++;
        }
        System.out.println("-------------------");
    }

   
    public void eliminarCancion(String tituloBuscado) {
        if (cabeza == null) {
            System.out.println("La playlist está vacía.");
            return;
        }

        
        if (cabeza.titulo.equalsIgnoreCase(tituloBuscado)) {
            cabeza = cabeza.siguiente; // Movemos la cabeza al siguiente
            System.out.println("Canción '" + tituloBuscado + "' eliminada con éxito.");
            return;
        }

        
        Cancion actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.titulo.equalsIgnoreCase(tituloBuscado)) {
            actual = actual.siguiente;
        }

        if (actual.siguiente != null) {
            
            actual.siguiente = actual.siguiente.siguiente;
            System.out.println("Canción '" + tituloBuscado + "' eliminada con éxito.");
        } else {
            System.out.println("No se encontró ninguna canción con el título: " + tituloBuscado);
        }
    }

        public static void main(String[] args) {
        Playlist miPlaylist = new Playlist();

        
        miPlaylist.insertarAlInicio("Blinding Lights", "The Weeknd", 200);
        miPlaylist.insertarAlInicio("Despacito", "Luis Fonsi", 240);
        miPlaylist.insertarAlInicio("Shape of You", "Ed Sheeran", 233);

       
        miPlaylist.mostrarPlaylist();

        System.out.println("\nBuscando y eliminando 'Despacito'...");
        miPlaylist.eliminarCancion("Despacito");

        System.out.println();
        miPlaylist.mostrarPlaylist();
    }
}