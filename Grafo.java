import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Grafo {

    private final Map<String, List<String>> adyacencia = new LinkedHashMap<>();

    public void agregarNodo(String nodo) {
        adyacencia.putIfAbsent(nodo, new ArrayList<>());
    }

    public void conectar(String origen, String destino) {
        agregarNodo(origen);
        agregarNodo(destino);

        if (!adyacencia.get(origen).contains(destino)) {
            adyacencia.get(origen).add(destino);
        }
        if (!adyacencia.get(destino).contains(origen)) {
            adyacencia.get(destino).add(origen);
        }
    }

    public void mostrarConexiones() {
        System.out.println("=== Lista de Adyacencia ===");
        for (Map.Entry<String, List<String>> entrada : adyacencia.entrySet()) {
            System.out.println("Nodo [" + entrada.getKey() + "] -> conectado con: " + entrada.getValue());
        }
    }

    public void mostrarVistaVisual() {
        System.out.println("\n=== Vista Visual ===");
        for (String nodo : adyacencia.keySet()) {
            List<String> vecinos = adyacencia.get(nodo);
            if (vecinos.isEmpty()) {
                System.out.println("  (" + nodo + ")  [sin conexiones]");
            } else {
                String conexiones = String.join(", ", vecinos);
                System.out.println("  (" + nodo + ") --- vecinos: [" + conexiones + "]");
            }
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        grafo.conectar("A", "B");
        grafo.conectar("A", "C");
        grafo.conectar("B", "D");
        grafo.conectar("C", "D");
        grafo.agregarNodo("E"); 
        grafo.mostrarConexiones();
        grafo.mostrarVistaVisual();
    }
}