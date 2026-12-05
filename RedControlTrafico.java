import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class RedControlTrafico {

    public enum EstadoVia {
        HABILITADA,
        CONGESTIONADA,
        BLOQUEADA
    }

    public static class Via {
        private final String nombreCalle;
        private final String destino;
        private EstadoVia estado;

        public Via(String nombreCalle, String destino) {
            this.nombreCalle = nombreCalle;
            this.destino = destino;
            this.estado = EstadoVia.HABILITADA;
        }

        public String getNombreCalle() {
            return nombreCalle;
        }

        public String getDestino() {
            return destino;
        }

        public EstadoVia getEstado() {
            return estado;
        }

        public void setEstado(EstadoVia estado) {
            this.estado = estado;
        }

        public boolean esTransitable() {
            return estado != EstadoVia.BLOQUEADA;
        }

        @Override
        public String toString() {
            return destino + " [vía: " + nombreCalle + ", estado: " + estado + "]";
        }
    }

    // Lista de adyacencia: Intersección -> Lista de vías salientes
    private final Map<String, List<Via>> red = new LinkedHashMap<>();

    // 1. Agregar intersección
    public void agregarInterseccion(String interseccion) {
        red.putIfAbsent(interseccion, new ArrayList<>());
    }

    // 2. Agregar conexión entre vías (bidireccional por defecto; pasar false para un solo sentido)
    public void agregarConexion(String origen, String destino, String nombreCalle, boolean bidireccional) {
        agregarInterseccion(origen);
        agregarInterseccion(destino);

        red.get(origen).add(new Via(nombreCalle, destino));

        if (bidireccional) {
            red.get(destino).add(new Via(nombreCalle, origen));
        }
    }

    // 3. Consultar vecinos / rutas directas desde una intersección
    public List<Via> obtenerRutasDirectas(String interseccion) {
        if (!red.containsKey(interseccion)) {
            throw new IllegalArgumentException("Intersección no registrada: " + interseccion);
        }
        return red.get(interseccion);
    }

    public void imprimirRutasDirectas(String interseccion) {
        List<Via> rutas = obtenerRutasDirectas(interseccion);
        System.out.println("Rutas directas desde [" + interseccion + "]:");
        if (rutas.isEmpty()) {
            System.out.println("  - Sin salidas registradas.");
            return;
        }
        for (Via via : rutas) {
            System.out.println("  -> " + via);
        }
    }

    // 4. Marcar una vía como congestionada o bloqueada (o rehabilitada)
    public void actualizarEstadoVia(String origen, String destino, EstadoVia nuevoEstado, boolean enAmbosSentidos) {
        actualizarSentidoUnico(origen, destino, nuevoEstado);
        if (enAmbosSentidos) {
            actualizarSentidoUnico(destino, origen, nuevoEstado);
        }
    }

    private void actualizarSentidoUnico(String origen, String destino, EstadoVia nuevoEstado) {
        List<Via> salidas = red.get(origen);
        if (salidas == null) return;

        for (Via via : salidas) {
            if (via.getDestino().equals(destino)) {
                via.setEstado(nuevoEstado);
            }
        }
    }

    // 5. Verificar conexión directa transitable entre dos intersecciones
    public boolean existeConexionDirecta(String origen, String destino) {
        List<Via> salidas = red.get(origen);
        if (salidas == null) return false;

        for (Via via : salidas) {
            if (via.getDestino().equals(destino) && via.esTransitable()) {
                return true;
            }
        }
        return false;
    }

    // 6. Verificar si existe algún camino transitable (BFS) y devolver una ruta ejemplo
    public List<String> buscarCaminoDisponible(String inicio, String meta) {
        if (!red.containsKey(inicio) || !red.containsKey(meta)) {
            return List.of();
        }
        if (inicio.equals(meta)) {
            return List.of(inicio);
        }

        Queue<String> cola = new LinkedList<>();
        Set<String> visitados = new HashSet<>();
        Map<String, String> padre = new LinkedHashMap<>();

        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();

            for (Via via : red.get(actual)) {
                if (!via.esTransitable()) {
                    continue; // Ignora vías bloqueadas
                }
                String siguiente = via.getDestino();
                if (!visitados.contains(siguiente)) {
                    visitados.add(siguiente);
                    padre.put(siguiente, actual);
                    cola.add(siguiente);

                    if (siguiente.equals(meta)) {
                        return reconstruirRuta(padre, inicio, meta);
                    }
                }
            }
        }

        return List.of(); // No hay camino disponible
    }

    public boolean existeCaminoDisponible(String inicio, String meta) {
        return !buscarCaminoDisponible(inicio, meta).isEmpty();
    }

    private List<String> reconstruirRuta(Map<String, String> padre, String inicio, String meta) {
        LinkedList<String> ruta = new LinkedList<>();
        String paso = meta;
        while (paso != null) {
            ruta.addFirst(paso);
            paso = padre.get(paso);
        }
        if (!ruta.isEmpty() && ruta.getFirst().equals(inicio)) {
            return ruta;
        }
        return List.of();
    }

    public static void main(String[] args) {
        RedControlTrafico ciudad = new RedControlTrafico();

        // Intersecciones y vías
        ciudad.agregarConexion("A - Plaza Central", "B - Av. Bolívar", "Calle 1", true);
        ciudad.agregarConexion("B - Av. Bolívar", "C - Terminal", "Av. Bolívar", true);
        ciudad.agregarConexion("A - Plaza Central", "D - Parque Sur", "Av. Sur", true);
        ciudad.agregarConexion("D - Parque Sur", "C - Terminal", "Calle 5", true);

        System.out.println("--- Estado inicial ---");
        ciudad.imprimirRutasDirectas("A - Plaza Central");
        System.out.println("¿Conexión directa A -> B? " + ciudad.existeConexionDirecta("A - Plaza Central", "B - Av. Bolívar"));
        System.out.println("Camino disponible A -> C: " + ciudad.buscarCaminoDisponible("A - Plaza Central", "C - Terminal"));

        // Registrar congestión y cierre temporal
        ciudad.actualizarEstadoVia("A - Plaza Central", "B - Av. Bolívar", EstadoVia.CONGESTIONADA, true);
        ciudad.actualizarEstadoVia("B - Av. Bolívar", "C - Terminal", EstadoVia.BLOQUEADA, true);

        System.out.println("\n--- Tras congestión en A-B y bloqueo en B-C ---");
        ciudad.imprimirRutasDirectas("A - Plaza Central");
        System.out.println("¿Conexión directa transitable A -> B? " + ciudad.existeConexionDirecta("A - Plaza Central", "B - Av. Bolívar"));
        System.out.println("¿Existe camino disponible A -> C? " + ciudad.existeCaminoDisponible("A - Plaza Central", "C - Terminal"));
        System.out.println("Ruta alternativa A -> C: " + ciudad.buscarCaminoDisponible("A - Plaza Central", "C - Terminal"));

        // Bloquear también la ruta sur
        ciudad.actualizarEstadoVia("D - Parque Sur", "C - Terminal", EstadoVia.BLOQUEADA, true);
        System.out.println("\n--- Tras bloquear también D-C ---");
        System.out.println("¿Existe camino disponible A -> C? " + ciudad.existeCaminoDisponible("A - Plaza Central", "C - Terminal"));
        System.out.println("Ruta A -> C: " + ciudad.buscarCaminoDisponible("A - Plaza Central", "C - Terminal"));
    }
}