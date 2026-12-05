public class UnSoloNodo {

    static class Nodo {
        String id;
        int valor;

        Nodo(String id, int valor) {
            this.id = id;
            this.valor = valor;
        }

        void mostrar() {
            System.out.println("  (" + id + ": " + valor + ")");
        }
    }

    public static void main(String[] args) {
        Nodo n1 = new Nodo("A", 10);
        n1.mostrar();
    }
}