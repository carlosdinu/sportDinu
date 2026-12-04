package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Pestaña: Ocupación por actividad (pendiente).
 *
 * @author Carlos Dinu
 */
public class PanelOcupacion extends JPanel {

    private static final long serialVersionUID = 1L;

    public PanelOcupacion() {
        setLayout(new BorderLayout());
        add(new JLabel("Ocupación por actividad (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}