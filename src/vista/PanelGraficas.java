package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Pestaña: Gráfico de reservas por actividad (pendiente).
 *
 * @author Carlos Dinu
 */
public class PanelGraficas extends JPanel {

    private static final long serialVersionUID = 1L;

    public PanelGraficas() {
        setLayout(new BorderLayout());
        add(new JLabel("Gráfico de reservas por actividad (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}