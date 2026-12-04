import javax.swing.*;

public class Main_3_3 {
    public static void main(String[] args) {
        char[] letras = {'A','B','C','D','E','F','G','H','I','J','K','L','M',
                'N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};

        try {
            int posicion = Integer.parseInt(
                    JOptionPane.showInputDialog("Teclea una posición (0-" + (letras.length - 1) + ")")
            );

            if (posicion >= 0 && posicion < letras.length) {
                JOptionPane.showMessageDialog(null, "La letra es: " + letras[posicion]);
            } else {
                JOptionPane.showMessageDialog(null, "Posición fuera de rango");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debes escribir un número válido");
        }
    }
};