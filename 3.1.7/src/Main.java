import java.util.Scanner;

public class Main {
    static final Scanner sc = new Scanner(System.in);

    static int leerEntero(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero.");
            }
        }
    }

    public static void main(String[] args) {
        final int N = 4;
        int[][] m = new int[N][N];
        boolean rellena = false;
        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Rellenar la matriz");
            System.out.println("2. Suma de una fila");
            System.out.println("3. Suma de una columna");
            System.out.println("4. Suma de la diagonal principal");
            System.out.println("5. Suma de la diagonal inversa");
            System.out.println("6. Media de todos los valores");
            System.out.println("7. Salir");
            opcion = leerEntero("Opción: ");

            if (opcion >= 2 && opcion <= 6 && !rellena) {
                System.out.println("Primero debes rellenar la matriz (opción 1).");
                continue;
            }
            switch (opcion) {
                case 1:
                    for (int i = 0; i < N; i++)
                        for (int j = 0; j < N; j++)
                            m[i][j] = leerEntero("Elemento [" + i + "][" + j + "]: ");
                    rellena = true;
                    break;
                case 2: {
                    int f;
                    do {
                        f = leerEntero("Fila (0-" + (N - 1) + "): ");
                        if (f < 0 || f >= N) System.out.println("Fila incorrecta.");
                    } while (f < 0 || f >= N);
                    int suma = 0;
                    for (int j = 0; j < N; j++) suma += m[f][j];
                    System.out.println("Suma de la fila " + f + ": " + suma);
                    break;
                }
                case 3: {
                    int c;
                    do {
                        c = leerEntero("Columna (0-" + (N - 1) + "): ");
                        if (c < 0 || c >= N) System.out.println("Columna incorrecta.");
                    } while (c < 0 || c >= N);
                    int suma = 0;
                    for (int i = 0; i < N; i++) suma += m[i][c];
                    System.out.println("Suma de la columna " + c + ": " + suma);
                    break;
                }
                case 4: {
                    int suma = 0;
                    for (int i = 0; i < N; i++) suma += m[i][i];
                    System.out.println("Diagonal principal: " + suma);
                    break;
                }
                case 5: {
                    int suma = 0;
                    for (int i = 0; i < N; i++) suma += m[i][N - 1 - i];
                    System.out.println("Diagonal inversa: " + suma);
                    break;
                }
                case 6: {
                    int suma = 0;
                    for (int i = 0; i < N; i++)
                        for (int j = 0; j < N; j++) suma += m[i][j];
                    System.out.println("Media: " + (double) suma / (N * N));
                    break;
                }
                case 7:
                    System.out.println("Adiós.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 7);
    }
}