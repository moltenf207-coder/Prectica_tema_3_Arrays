<<<<<<< HEAD
import java.util.Random;
=======
>>>>>>> f66a10ebc0b161d06efddfaa8f5730e258a752cf
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
<<<<<<< HEAD
        int n;
        do {
            System.out.print("¿Cuántos números generar? ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] v = new int[n];
        Random rnd = new Random();
        int suma = 0;

        for (int i = 0; i < n; i++) {
            v[i] = rnd.nextInt(100); // de 0 a 99
            suma += v[i];
            System.out.println("Posición " + i + ": " + v[i]);
        }

        System.out.println("Suma total: " + suma);
=======
        double[] v = new double[10];

        for (int i = 0; i < v.length; i++) {
            System.out.print("valor " + (i + 1) + ": ");
            v[i] = sc.nextDouble();
        }

        double max = v[0], min = v[0];
        for (int i = 1; i < v.length; i++) {
            if (v[i] > max) max = v[i];
            if (v[i] < min) min = v[i];
        }

        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);
>>>>>>> f66a10ebc0b161d06efddfaa8f5730e258a752cf
    }
}