package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Pestaña: Gestión de socios (pendiente).
 *
 * @author Carlos Dinu
 */
public class PanelSocios extends JPanel {

    private static final long serialVersionUID = 1L;

    public PanelSocios() {
        setLayout(new BorderLayout());
        add(new JLabel("Gestión de socios (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}