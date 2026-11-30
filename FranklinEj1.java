import java.util.InputMismatchException;
import java.util.Scanner;

public class FranklinEj1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] codigos = new String[3];
        int[][] cargas = new int[3][2];
        codigos[0] = "LAB-01";
        codigos[1] = null;

        System.out.print("Codigo para posicion 2 (o escriba NULO): ");
        String datoCod = sc.next();
        if (!datoCod.equalsIgnoreCase("NULO")) {
            codigos[2] = datoCod;
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Carga en [" + i + "][" + j + "]: ");
                boolean Numcheck = false;

                do {
                    try {
                        cargas[i][j] = Integer.parseInt(sc.next());
                        Numcheck = true;
                    } catch (NumberFormatException nme) {
                        System.out.println("Por favor ingresa un número.");
                    }
                } while (!Numcheck);
            }
        }

        System.out.print("Indice de codigo a inspeccionar: ");
        int longitudTexto = 0;
        boolean nullcheck = false;

        do {
            try {
                int idx = sc.nextInt();
                longitudTexto = codigos[idx].length();
                nullcheck = true;
            } catch (InputMismatchException ime) {
                System.out.print("Debe ingresar un indice entero (0 a 2): ");
                sc.next(); 
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.print("Indice fuera de rango (0 a 2). Intente de nuevo: ");
            } catch (NullPointerException npe) {
                System.out.println("Esta posicion es nula.");
                nullcheck = true;
            }
        } while (!nullcheck);

        boolean numbercheck = false;

        do {
            try {
                System.out.println("Fila de carga a dividir: ");
                int r = sc.nextInt();
                System.out.println("Columna de carga a dividir: ");
                int c = sc.nextInt();
                System.out.print("Denominador: ");
                int denom = sc.nextInt();

                int divisionEntera = cargas[r][c] / denom; 
                double ratio = (double) cargas[r][c] / denom;

                if (divisionEntera == 0 && cargas[r][c] != 0) {
                    
                }

                System.out.println("Longitud: " + longitudTexto + " | Ratio: " + ratio);
                numbercheck = true;
            } catch (InputMismatchException ime) {
                System.out.println("Ingresa un dato válido");
                sc.next(); 
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Fila o columna fuera de rango.");
            } catch (ArithmeticException ae) {
                System.out.println("No se puede dividir entre cero.");
            }
        } while (!numbercheck);

        sc.close();
    }
}