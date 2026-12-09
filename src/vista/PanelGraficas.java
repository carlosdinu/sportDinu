package vista;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelGraficas extends JPanel {

    public PanelGraficas() {
        setLayout(new BorderLayout());
        add(new JLabel("Gráfico de reservas por actividad (pendiente)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}