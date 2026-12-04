import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Main {

    static final String TITULO = "Lista de números";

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

    static double leerReal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(pedir(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                error("Introduce un número válido.");
            }
        }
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


    public static void main(String[] args) {
        ArrayList<Double> lista = new ArrayList<>();

        int otro;
        do {
            lista.add(leerReal("Introduce un número real:"));
            otro = JOptionPane.showConfirmDialog(null, "¿Quieres introducir otro?",
                    TITULO, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        } while (otro == JOptionPane.YES_OPTION);

        char opcion;
        do {
            String linea = pedir(menu()).toLowerCase();
            opcion = linea.isEmpty() ? ' ' : linea.charAt(0);

            switch (opcion) {
                case 'a':
                    maxMin(lista);
                    break;
                case 'b':
                    buscar(lista);
                    break;
                case 'c':
                    buscarYBorrar(lista);
                    break;
                case 'd':
                    convertirEnArray(lista);
                    break;
                case 'e':
                    numElementos(lista);
                    break;
                case 'f':
                    lista.add(leerReal("Valor a insertar al final:"));
                    info("Elemento añadido.");
                    break;
                case 'g':
                    insertarEnPosicion(lista);
                    break;
                case 'h':
                    borrarPosicion(lista);
                    break;
                case 'i':
                    sumaYMedia(lista);
                    break;
                case 'j':
                    info("Programa finalizado.");
                    break;
                default:
                    error("Opción no válida.");
            }
        } while (opcion != 'j');
    }

    static String menu() {
        return """
                ===== MENÚ =====
                a) Valor máximo y mínimo
                b) Buscar un número
                c) Buscar y borrar un número
                d) Convertir a array
                e) Número de elementos
                f) Insertar al final
                g) Insertar en una posición
                h) Borrar de una posición
                i) Suma y media
                j) Finalizar
                
                Elige una opción:""";
    }

    static void maxMin(ArrayList<Double> lista) {
        if (lista.isEmpty()) {
            info("La lista está vacía.");
            return;
        }
        info("Máximo: " + Collections.max(lista) + "\nMínimo: " + Collections.min(lista));
    }

    static void buscar(ArrayList<Double> lista) {
        double valor = leerReal("Número a buscar:");
        int pos = lista.indexOf(valor);
        if (pos != -1) {
            info("Encontrado en la posición " + pos + ".");
        } else {
            info("El número no se encuentra en la lista.");
        }
    }

    static void buscarYBorrar(ArrayList<Double> lista) {
        double valor = leerReal("Número a borrar:");
        // remove(Object) devuelve true si lo encontró y lo eliminó
        if (lista.remove(valor)) {
            info("Número encontrado y borrado.");
        } else {
            error("El número no existe en la lista.");
        }
    }

    static void convertirEnArray(ArrayList<Double> lista) {
        Double[] array = lista.toArray(new Double[0]);
        info("Array: " + Arrays.toString(array));
    }

    static void numElementos(ArrayList<Double> lista) {
        if (!lista.isEmpty()) {
            info("Número de elementos: " + lista.size());
        } else {
            info("La lista está vacía.");
        }
    }

    static void insertarEnPosicion(ArrayList<Double> lista) {
        int pos = leerEntero("Posición (0 a " + lista.size() + "):");
        if (pos < 0 || pos > lista.size()) {
            error("Posición fuera de rango.");
            return;
        }
        lista.add(pos, leerReal("Valor a insertar:"));
        info("Elemento insertado.");
    }

    static void borrarPosicion(ArrayList<Double> lista) {
        if (lista.isEmpty()) {
            info("La lista está vacía.");
            return;
        }
        int pos = leerEntero("Posición a borrar (0 a " + (lista.size() - 1) + "):");
        if (pos < 0 || pos >= lista.size()) {
            error("Posición fuera de rango.");
            return;
        }
        double borrado = lista.remove(pos); // remove(int) elimina por índice
        info("Elemento " + borrado + " borrado.");
    }

    static void sumaYMedia(ArrayList<Double> lista) {
        if (lista.isEmpty()) {
            info("La lista está vacía.");
            return;
        }
        double suma = 0;
        for (double d : lista) {
            suma += d;
        }
        info(String.format("Suma: %.2f%nMedia: %.2f", suma, suma / lista.size()));
    }
}