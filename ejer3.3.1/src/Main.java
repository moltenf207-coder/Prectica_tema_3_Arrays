import javax.swing.JOptionPane;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    static final String TITULO = "Mercado de invierno";

    // Un conjunto por cada rol
    static final Set<String> porteros = new TreeSet<>();
    static final Set<String> defensas = new TreeSet<>();
    static final Set<String> centrocampistas = new TreeSet<>();
    static final Set<String> delanteros = new TreeSet<>();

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
                ===== MERCADO DE INVIERNO =====
                1) Alta de jugador
                2) Baja de jugador
                3) Modificar jugador
                4) Mostrar jugadores
                5) Salir

                Elige una opción:""";
    }

    // Devuelve el conjunto del rol elegido, o null si no es válido
    static Set<String> elegirConjunto() {
        String r = pedir("""
                Rol del jugador:
                1) Portero
                2) Defensa
                3) Centrocampista
                4) Delantero

                Elige un rol:""");
        return switch (r) {
            case "1" -> porteros;
            case "2" -> defensas;
            case "3" -> centrocampistas;
            case "4" -> delanteros;
            default -> {
                error("Rol no válido.");
                yield null;
            }
        };
    }

    public static void main(String[] args) {
        char opcion;
        do {
            String linea = pedir(menu());
            opcion = linea.isEmpty() ? ' ' : linea.charAt(0);

            switch (opcion) {
                case '1':
                    alta();
                    break;
                case '2':
                    baja();
                    break;
                case '3':
                    modificar();
                    break;
                case '4':
                    mostrar();
                    break;
                case '5':
                    info("Programa finalizado.");
                    break;
                default:
                    error("Opción no válida.");
            }
        } while (opcion != '5');
    }

    static void alta() {
        Set<String> s = elegirConjunto();
        if (s == null) return;
        String nombre = pedir("Nombre del jugador:");
        if (nombre.isEmpty()) {
            error("El nombre no puede estar vacío.");
        } else if (s.add(nombre)) {
            info("Jugador dado de alta.");
        } else {
            error("Ese jugador ya existe en este rol.");
        }
    }

    static void baja() {
        Set<String> s = elegirConjunto();
        if (s == null) return;
        String nombre = pedir("Nombre del jugador a dar de baja:");
        if (s.remove(nombre)) {
            info("Jugador dado de baja.");
        } else {
            error("El jugador no existe en este rol.");
        }
    }

    static void modificar() {
        Set<String> s = elegirConjunto();
        if (s == null) return;
        String viejo = pedir("Nombre actual del jugador:");
        if (!s.contains(viejo)) {
            error("El jugador no existe en este rol.");
            return;
        }
        String nuevo = pedir("Nombre nuevo:");
        if (nuevo.isEmpty()) {
            error("El nombre no puede estar vacío.");
            return;
        }
        s.remove(viejo);
        s.add(nuevo);
        info("Jugador modificado.");
    }

    static void mostrar() {
        info("Porteros: " + porteros
                + "\nDefensas: " + defensas
                + "\nCentrocampistas: " + centrocampistas
                + "\nDelanteros: " + delanteros);
    }
}