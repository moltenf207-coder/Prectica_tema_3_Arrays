import java.text.Normalizer;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un texto: ");
        String texto = sc.nextLine();
        // Quitamos tildes y pasamos a mayúsculas
        texto = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").toUpperCase();
        int[] contador = new int[26];
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= 'A' && c <= 'Z') contador[c - 'A']++;
        }
        for (int i = 0; i < contador.length; i++) {
            if (contador[i] > 0) {
                System.out.println((char) ('A' + i) + ": " + contador[i]);
            }
        }
    }
}
