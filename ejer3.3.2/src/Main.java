import java.time.LocalDate;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.Queue;

public class Main {

    static final String TITULO = "Productos caducados";

    static String pedir(String mensaje) {
        String s = JOptionPane.showInputDialog(null, mensaje, TITULO,
                JOptionPane.QUESTION_MESSAGE);
        if (s == null) System.exit(0);
        return s.trim();
    }

    static void info(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, TITULO,
                JOptionPane.INFORMATION_MESSAGE);
    }

    static void error(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(pedir(mensaje));
            } catch (NumberFormatException e) {
                error("Introduce un número entero.");
            }
        }
    }

    static LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                return LocalDate.parse(pedir(mensaje + " (aaaa-mm-dd):"));
            } catch (DateTimeParseException e) {
                error("Formato de fecha incorrecto.");
            }
        }
    }

    public static void main(String[] args) {
        Queue<String> nombres = new LinkedList<>();
        Queue<LocalDate> fechas = new LinkedList<>();

        int otro;
        do {
            nombres.add(pedir("Nombre del producto:"));
            fechas.add(leerFecha("Fecha de caducidad"));
            otro = JOptionPane.showConfirmDialog(null, "¿Quieres introducir otro producto?",
                    TITULO, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        } while (otro == JOptionPane.YES_OPTION);

        LocalDate referencia = leerFecha("Fecha de referencia");

        // Se recorren las colas una vez: si el producto no ha caducado, se vuelve a encolar
        StringBuilder eliminados = new StringBuilder();
        int total = fechas.size();
        for (int i = 0; i < total; i++) {
            LocalDate f = fechas.poll();
            String n = nombres.poll();
            if (f.isBefore(referencia)) {
                eliminados.append("- ").append(n).append(" (").append(f).append(")\n");
            } else {
                fechas.add(f);
                nombres.add(n);
            }
        }

        info("Productos eliminados:\n"
                + (eliminados.length() == 0 ? "Ninguno\n" : eliminados)
                + "\nProductos que quedan:\n"
                + "Nombres: " + nombres + "\nFechas: " + fechas);
    }
}