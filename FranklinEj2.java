import java.util.InputMismatchException;
import java.util.Scanner;

public class FranklinEj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] descripciones = {"ServidorA", null, "RouterPrincipal", null};
        int[][] tiemposMs = new int[4][2];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                boolean tiempoValido = false;
                do {
                    try {
                        System.out.print("Tiempo [" + i + "][" + j + "]: ");
                        tiemposMs[i][j] = Integer.parseInt(sc.next());
                        tiempoValido = true;
                    } catch (NumberFormatException nfe) {
                        System.out.println("Entrada invalida. Ingrese un numero entero.");
                    }
                } while (!tiempoValido);
            }
        }

        String mayus = "";
        boolean descValida = false;
        do {
            try {
                System.out.print("Indice de descripcion a convertir a mayusculas (0 a 3): ");
                int posDesc = sc.nextInt();
                mayus = descripciones[posDesc].toUpperCase();
                descValida = true;
            } catch (InputMismatchException ime) {
                System.out.println("Debe ingresar un numero entero.");
                sc.next(); 
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Indice fuera de rango. Use un valor entre 0 y 3.");
            } catch (NullPointerException npe) {
                System.out.println("La descripcion en esa posicion es nula.");
                descValida = true;
            }
        } while (!descValida);

        int prom = 0;
        boolean calculoValido = false;
        do {
            try {
                System.out.print("Fila y columna de tiempo a promediar: ");
                int f = sc.nextInt();
                int col = sc.nextInt();
                System.out.print("Divisor: ");
                int div = sc.nextInt();

                prom = tiemposMs[f][col] / div;
                calculoValido = true;
            } catch (InputMismatchException ime) {
                System.out.println("Debe ingresar numeros enteros.");
                sc.next(); 
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Fila o columna fuera de rango (filas 0-3, columnas 0-1).");
            } catch (ArithmeticException ae) {
                System.out.println("No se puede dividir entre cero.");
            }
        } while (!calculoValido);

        System.out.println("Descripcion: " + mayus + " | Promedio: " + prom);
        sc.close();
    }
}