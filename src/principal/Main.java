/**
 * Clase principal del programa. Solo crea la ventana principal y la hace visible.
 * @author Carlos Dinu
 */

package principal;

import vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
    }
}