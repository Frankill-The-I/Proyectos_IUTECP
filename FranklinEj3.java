import java.util.InputMismatchException;
import java.util.Scanner;

public class FranklinEj3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] turnos = new String[2];
        int[][] horasTurno = new int[2][3];

        System.out.print("Etiqueta turno 0 (o VACIO para null): ");
        String t0 = sc.next();
        turnos[0] = t0.equals("VACIO") ? null : t0;

        System.out.print("Etiqueta turno 1 (o VACIO para null): ");
        String t1 = sc.next();
        turnos[1] = t1.equals("VACIO") ? null : t1;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                boolean horaValida = false;
                do {
                    try {
                        System.out.print("Horas [" + i + "][" + j + "]: ");
                        int valorHora = Integer.parseInt(sc.next());

                        if (valorHora < 0) {
                            throw new IllegalArgumentException("Las horas no pueden ser negativas.");
                        }

                        horasTurno[i][j] = valorHora;
                        horaValida = true;
                    } catch (NumberFormatException nfe) {
                        System.out.println("Entrada invalida. Ingrese un numero entero.");
                    } catch (IllegalArgumentException iae) {
                        System.out.println("Argumento no valido: " + iae.getMessage());
                    }
                } while (!horaValida);
            }
        }

        int caracteres = 0;
        boolean turnoValido = false;
        do {
            try {
                System.out.print("Indice de turno a validar (0 o 1): ");
                int idxT = sc.nextInt();
                caracteres = turnos[idxT].length();
                turnoValido = true;
            } catch (InputMismatchException ime) {
                System.out.println("Debe ingresar un numero entero.");
                sc.next();
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Indice fuera de rango. Use 0 o 1.");
            } catch (NullPointerException npe) {
                System.out.println("El turno seleccionado es nulo.");
                turnoValido = true;
            }
        } while (!turnoValido);

        int cociente = 0;
        boolean divisionValida = false;
        do {
            try {
                System.out.print("Fila, columna y divisor: ");
                int f = sc.nextInt();
                int c = sc.nextInt();
                int d = sc.nextInt();

                cociente = horasTurno[f][c] / d;
                divisionValida = true;
            } catch (InputMismatchException ime) {
                System.out.println("Debe ingresar numeros enteros.");
                sc.next();
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Fila o columna fuera de rango (filas 0-1, columnas 0-2).");
            } catch (ArithmeticException ae) {
                System.out.println("No se puede dividir entre cero.");
            }
        } while (!divisionValida);

        System.out.println("Caracteres: " + caracteres + " | Cociente: " + cociente);
        sc.close();
    }
}