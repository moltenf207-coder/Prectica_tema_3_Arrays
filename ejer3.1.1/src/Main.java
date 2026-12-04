import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
    }
}