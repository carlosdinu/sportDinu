package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelOcupacion extends JPanel {

    public PanelOcupacion() {
        setLayout(new BorderLayout());
        add(new JLabel("Ocupación por actividad (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}