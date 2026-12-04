package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Pestaña: Actividades y reservas (pendiente).
 *
 * @author Carlos Dinu
 */
public class PanelReservas extends JPanel {

    private static final long serialVersionUID = 1L;

    public PanelReservas() {
        setLayout(new BorderLayout());
        add(new JLabel("Actividades y reservas (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}