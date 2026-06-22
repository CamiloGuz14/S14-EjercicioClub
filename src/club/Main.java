package club;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            VentanaClub ventana = new VentanaClub();
            ventana.setVisible(true);
        });
    }
}