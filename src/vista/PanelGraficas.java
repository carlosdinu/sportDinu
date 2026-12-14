/**
 * Pestaña 3: gráfico de barras horizontales hecho con Graphics2D que muestra
 * el ranking de plazas reservadas por actividad. Se repinta al reservar o borrar.
 * @author Carlos Dinu
 */

package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;

import javax.swing.JPanel;

import modelo.Actividad;
import modelo.Gimnasio;

public class PanelGraficas extends JPanel {

    private static final long serialVersionUID = 1L;

    private Gimnasio gimnasio;

    public PanelGraficas(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        List<Actividad> actividades = gimnasio.getActividades();
        int n = actividades.size();

        String[] nombres = new String[n];
        int[] totales = new int[n];
        for (int i = 0; i < n; i++) {
            nombres[i] = actividades.get(i).getNombre();
            totales[i] = gimnasio.getTotalPlazasActividad(actividades.get(i));
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (totales[j] < totales[j + 1]) {
                    int auxTotal = totales[j];
                    totales[j] = totales[j + 1];
                    totales[j + 1] = auxTotal;

                    String auxNombre = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = auxNombre;
                }
            }
        }

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.BOLD, 18));
        g2.drawString("Ranking de reservas por actividad", 20, 35);

        int maximo = totales[0];
        if (maximo == 0) {
            g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
            g2.drawString("Todavía no hay reservas.", 20, 70);
            return;
        }

        int margenIzq = 120;      
        int margenDer = 110;       
        int altoBarra = 35;
        int separacion = 20;
        int y = 70;
        int anchoMaximo = getWidth() - margenIzq - margenDer;

        g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        for (int i = 0; i < n; i++) {
            int ancho = totales[i] * anchoMaximo / maximo;

            g2.setColor(Color.BLACK);
            g2.drawString(nombres[i], 20, y + 23);

            g2.setColor(new Color(52, 120, 200));
            g2.fillRect(margenIzq, y, ancho, altoBarra);
            g2.setColor(Color.DARK_GRAY);
            g2.drawRect(margenIzq, y, ancho, altoBarra);

            g2.setColor(Color.BLACK);
            g2.drawString(totales[i] + " plazas", margenIzq + ancho + 10, y + 23);

            y = y + altoBarra + separacion;
        }
    }
}