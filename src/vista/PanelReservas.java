package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelReservas extends JPanel {

    public PanelReservas() {
        setLayout(new BorderLayout());
        add(new JLabel("Actividades y reservas (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}