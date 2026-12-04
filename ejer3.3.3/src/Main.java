import javax.swing.JOptionPane;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    static final String TITULO = "Pila de libros";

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

    static String menu() {
        return """
                ===== PILA DE LIBROS =====
                a) Añadir un libro
                b) Consultar el libro superior
                c) Retirar el libro superior
                d) Mostrar todos los libros
                e) Verificar si la pila está vacía
                f) Salir

                Elige una opción:""";
    }

    public static void main(String[] args) {
        Deque<String> pila = new ArrayDeque<>();

        char opcion;
        do {
            String linea = pedir(menu()).toLowerCase();
            opcion = linea.isEmpty() ? ' ' : linea.charAt(0);

            switch (opcion) {
                case 'a':
                    String titulo = pedir("Título del libro:");
                    if (titulo.isEmpty()) {
                        error("El título no puede estar vacío.");
                    } else {
                        pila.push(titulo);
                        info("Libro añadido.");
                    }
                    break;
                case 'b':
                    if (pila.isEmpty()) {
                        info("La pila está vacía.");
                    } else {
                        info("Libro superior: " + pila.peek());
                    }
                    break;
                case 'c':
                    if (pila.isEmpty()) {
                        error("La pila está vacía.");
                    } else {
                        info("Libro retirado: " + pila.pop());
                    }
                    break;
                case 'd':
                    mostrar(pila);
                    break;
                case 'e':
                    info(pila.isEmpty() ? "La pila está vacía."
                            : "La pila NO está vacía (" + pila.size() + " libros).");
                    break;
                case 'f':
                    info("Programa finalizado.");
                    break;
                default:
                    error("Opción no válida.");
            }
        } while (opcion != 'f');
    }

    // El iterador recorre la pila desde la cima: del más reciente al más antiguo
    static void mostrar(Deque<String> pila) {
        if (pila.isEmpty()) {
            info("La pila está vacía.");
            return;
        }
        StringBuilder sb = new StringBuilder("Libros (del más reciente al más antiguo):\n");
        for (String libro : pila) {
            sb.append("- ").append(libro).append("\n");
        }
        info(sb.toString());
    }
}