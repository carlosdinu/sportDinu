/**
 * Barra de progreso vertical dibujada a mano. Sube o baja animada con un Timer
 * y cambia de color según el porcentaje: verde, naranja o rojo.
 * @author Carlos Dinu
 */

package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;
import javax.swing.Timer;

public class BarraOcupacion extends JPanel {

    private static final long serialVersionUID = 1L;

    private int porcentajeActual = 0;  
    private int porcentajeObjetivo = 0; 
    private Timer timer;

    public BarraOcupacion() {
        setPreferredSize(new Dimension(180, 360));

        timer = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (porcentajeActual < porcentajeObjetivo) {
                    porcentajeActual++;
                } else if (porcentajeActual > porcentajeObjetivo) {
                    porcentajeActual--;
                } else {
                    timer.stop();
                }
                repaint();
            }
        });
    }

    public void setPorcentaje(int porcentaje) {
        porcentajeObjetivo = porcentaje;
        timer.start();
    }

    private Color getColor(int porcentaje) {
        if (porcentaje < 50) {
            return new Color(76, 175, 80);   // verde
        } else if (porcentaje < 80) {
            return new Color(255, 152, 0);   // naranja
        } else {
            return new Color(229, 57, 53);   // rojo
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = 50;
        int y = 10;
        int ancho = getWidth() - 100;
        int alto = getHeight() - 60;

        g2.setColor(new Color(225, 225, 225));
        g2.fillRect(x, y, ancho, alto);

        int altoRelleno = alto * porcentajeActual / 100;
        g2.setColor(getColor(porcentajeActual));
        g2.fillRect(x, y + alto - altoRelleno, ancho, altoRelleno);

        g2.setColor(Color.DARK_GRAY);
        g2.drawRect(x, y, ancho, alto);

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.BOLD, 18));
        String texto = porcentajeActual + " %";
        int anchoTexto = g2.getFontMetrics().stringWidth(texto);
        g2.drawString(texto, x + (ancho - anchoTexto) / 2, y + alto + 35);
    }
}