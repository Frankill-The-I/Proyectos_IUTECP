import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EvaluacionGrafo {

    static class Nodo {
        String id;
        String valor;
        List<Nodo> vecinos = new ArrayList<>();

        Nodo(String id, String valor) {
            this.id = id;
            this.valor = valor;
        }

        void conectarUnidireccional(Nodo otro) {
            if(!this.vecinos.contains(otro)){
                this.vecinos.add(otro);

            }
            
        }
    
        void conectarBidireccional(Nodo otro) {
            if(!this.vecinos.contains(otro)){
                this.vecinos.add(otro);

            }
            if (!otro.vecinos.contains(this)){
                otro.vecinos.add(this);
            }
        }

        void mostrar() {
            System.out.println("  (" + id + ": " + valor + ") <---> vecino: " +
                    vecinos.stream().map(v -> v.id + "(" + v.valor + ")").toList());
        }
    }
    private final Map<String, Nodo> nodos = new LinkedHashMap<>();

    public void agregarNodo(String id, String valor){
        nodos.putIfAbsent(id, new Nodo(id, valor));
    }

    
    public void conectarBidireccional(String id1, String id2){
        Nodo n1 = nodos.get(id1);
        Nodo n2 = nodos.get(id2);
        
        if (n1 !=null && n2 !=null){
            n1.conectarBidireccional(n2);
        }
    }

    public void conectarUnidireccional(String idOrigen, String idDestino){
        Nodo origen = nodos.get(idOrigen);
        Nodo destino = nodos.get(idDestino);
        
        if (origen !=null && destino !=null){
            origen.conectarUnidireccional(destino);
        }
    }


    public void mostrarTodos(){
        for (Nodo nodo : nodos.values()){
            nodo.mostrar();
        }
    }

    public static void main(String[] args) {
    EvaluacionGrafo grafo = new EvaluacionGrafo();

    grafo.agregarNodo("A", "Calle Plaza");
    grafo.agregarNodo("B", "Calle Zamora");
    grafo.agregarNodo("C", "Calle Perez");
    grafo.conectarBidireccional("A", "B");
    grafo.conectarUnidireccional("C", "A");

    grafo.mostrarTodos();
}
}