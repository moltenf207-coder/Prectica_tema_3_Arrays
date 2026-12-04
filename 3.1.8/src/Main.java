import javax.swing.JOptionPane;

public class Ejercicio8 {

    // Cuadro de entrada: si se pulsa Cancelar (null) el programa termina
    static String pedir(String mensaje) {
        String s = JOptionPane.showInputDialog(null, mensaje, "Notas de la clase",
                JOptionPane.QUESTION_MESSAGE);
        if (s == null) System.exit(0);
        return s.trim();
    }

    static int leerEnteroPositivo(String mensaje) {
        while (true) {
            try {
                int n = Integer.parseInt(pedir(mensaje));
                if (n > 0) return n;
                JOptionPane.showMessageDialog(null, "Debe ser mayor que 0.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número entero.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    static double leerNota(String mensaje) {
        while (true) {
            try {
                double n = Double.parseDouble(pedir(mensaje).replace(',', '.'));
                if (n >= 0 && n <= 10) return n;
                JOptionPane.showMessageDialog(null, "La nota debe estar entre 0 y 10.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número válido.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Varargs (apartado 3.2.3): dentro del método se trata como un array
    static double media(double... valores) {
        double suma = 0;
        for (double v : valores) suma += v;
        return suma / valores.length;
    }

    public static void main(String[] args) {
        int alumnos = leerEnteroPositivo("Número de alumnos:");
        int asignaturas = leerEnteroPositivo("Número de asignaturas:");

        // Matriz: filas = alumnos, columnas = asignaturas
        double[][] notas = new double[alumnos][asignaturas];
        for (int i = 0; i < alumnos; i++) {
            for (int j = 0; j < asignaturas; j++) {
                notas[i][j] = leerNota("Nota del alumno " + (i + 1)
                        + " en la asignatura " + (j + 1) + ":");
            }
        }

        StringBuilder resultado = new StringBuilder();

        resultado.append("MEDIA DE CADA ALUMNO\n");
        for (int i = 0; i < alumnos; i++) {
            resultado.append(String.format("  Alumno %d: %.2f%n", i + 1, media(notas[i])));
        }

        resultado.append("\nMEDIA DE CADA ASIGNATURA\n");
        for (int j = 0; j < asignaturas; j++) {
            double[] columna = new double[alumnos];
            for (int i = 0; i < alumnos; i++) columna[i] = notas[i][j];
            resultado.append(String.format("  Asignatura %d: %.2f%n", j + 1, media(columna)));
        }

        // Nota más alta y más baja con for mejorado
        double max = notas[0][0], min = notas[0][0];
        for (double[] fila : notas) {
            for (double nota : fila) {
                if (nota > max) max = nota;
                if (nota < min) min = nota;
            }
        }
        resultado.append("\nNota más alta: ").append(max);
        resultado.append("\nNota más baja: ").append(min);

        JOptionPane.showMessageDialog(null, resultado.toString(), "Resultados",
                JOptionPane.INFORMATION_MESSAGE);
    }
}