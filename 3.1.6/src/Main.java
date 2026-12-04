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
        int[] codigos = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
        int[] unidades = new int[codigos.length];

        while (true) {
            int codigo = leerEntero("Código del producto (-1 para terminar el día): ");
            if (codigo == -1) break;
            int idx = -1;
            for (int i = 0; i < codigos.length; i++) {
                if (codigos[i] == codigo) { idx = i; break; }
            }
            if (idx == -1) {
                System.out.println("Código no válido.");
                continue;
            }
            int uds;
            do {
                uds = leerEntero("Unidades vendidas: ");
                if (uds < 0) System.out.println("Error: no puede ser negativo.");
            } while (uds < 0);
            unidades[idx] += uds;
        }

        // Ordenar de menor a mayor por unidades (burbuja sobre ambos arrays a la vez)
        for (int i = 0; i < unidades.length - 1; i++) {
            for (int j = 0; j < unidades.length - 1 - i; j++) {
                if (unidades[j] > unidades[j + 1]) {
                    int tu = unidades[j]; unidades[j] = unidades[j + 1]; unidades[j + 1] = tu;
                    int tc = codigos[j]; codigos[j] = codigos[j + 1]; codigos[j + 1] = tc;
                }
            }
        }
        System.out.println("\nCódigo\tUnidades");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println(codigos[i] + "\t" + unidades[i]);
        }
    }
}
