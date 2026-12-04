package principal;

import javax.swing.SwingUtilities;

import vista.VentanaPrincipal;

/**
 * Punto de entrada de la aplicación Sport Dinu.
 *
 * @author Carlos Dinu
 */
public class Main {

    public static void main(String[] args) {
        // Swing debe crearse en su propio hilo (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}