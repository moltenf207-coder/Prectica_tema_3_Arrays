import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] meses = {"enero", "febrero", "marzo", "abril", "mayo", "junio",
                "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
        System.out.print("Introduce un mes: ");
        String mes = sc.nextLine().trim();
        boolean correcto = false;
        for (int i = 0; i < meses.length && !correcto; i++) {
            if (meses[i].equalsIgnoreCase(mes)) {
                correcto = true;
                System.out.println("Mes correcto (es el mes número " + (i + 1) + ").");
            }
        }
        if (!correcto) System.out.println("Mes incorrecto.");
    }
}