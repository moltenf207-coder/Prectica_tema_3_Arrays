import javax.swing.JOptionPane;

public class Main {

    static String pedir(String mensaje) {
        String s = JOptionPane.showInputDialog(null, mensaje, "Temperaturas",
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

    static double leerReal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(pedir(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un número válido.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        int nCiudades = leerEnteroPositivo("Número de ciudades:");
        String[] ciudades = new String[nCiudades];
        for (int i = 0; i < nCiudades; i++) {
            ciudades[i] = pedir("Nombre de la ciudad " + (i + 1) + ":");
        }
        int dias = leerEnteroPositivo("Número de días:");
        int horas = leerEnteroPositivo("Número de horas registradas por día:");

        double[][][] temp = new double[nCiudades][dias][horas];
        for (int c = 0; c < nCiudades; c++) {
            for (int d = 0; d < dias; d++) {
                for (int h = 0; h < horas; h++) {
                    temp[c][d][h] = leerReal(ciudades[c] + " - día " + (d + 1)
                            + ", hora " + (h + 1) + ":");
                }
            }
        }


        double[] sumaCiudad = new double[nCiudades];
        double[] sumaDia = new double[dias];
        for (int c = 0; c < nCiudades; c++) {
            for (int d = 0; d < dias; d++) {
                for (double t : temp[c][d]) {
                    sumaCiudad[c] += t;
                    sumaDia[d] += t;
                }
            }
        }

        StringBuilder resultado = new StringBuilder("TEMPERATURA MEDIA POR CIUDAD\n");
        for (int c = 0; c < nCiudades; c++) {
            resultado.append(String.format("  %s: %.2f °C%n", ciudades[c],
                    sumaCiudad[c] / (dias * horas)));
        }
        resultado.append("\nTEMPERATURA MEDIA POR DÍA (todas las ciudades)\n");
        for (int d = 0; d < dias; d++) {
            resultado.append(String.format("  Día %d: %.2f °C%n", d + 1,
                    sumaDia[d] / (nCiudades * horas)));
        }

        JOptionPane.showMessageDialog(null, resultado.toString(), "Resultados",
                JOptionPane.INFORMATION_MESSAGE);
    }
}