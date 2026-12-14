/**
 * Pestaña 4: permite elegir una actividad y un día y muestra su porcentaje
 * de ocupación con una barra vertical animada.
 * @author Carlos Dinu
 */

package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import modelo.Actividad;
import modelo.Gimnasio;

public class PanelOcupacion extends JPanel {

    private static final long serialVersionUID = 1L;

    private Gimnasio gimnasio;

    private JComboBox<Actividad> cmbActividad;
    private JComboBox<String> cmbDia;
    private JLabel lblDetalle;
    private BarraOcupacion barra;

    public PanelOcupacion(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        cmbActividad = new JComboBox<Actividad>();
        for (Actividad a : gimnasio.getActividades()) {
            cmbActividad.addItem(a);
        }
        cmbDia = new JComboBox<String>(Gimnasio.DIAS);

        ActionListener cambio = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizar();
            }
        };
        cmbActividad.addActionListener(cambio);
        cmbDia.addActionListener(cambio);

        arriba.add(new JLabel("Actividad:"));
        arriba.add(cmbActividad);
        arriba.add(new JLabel("Día:"));
        arriba.add(cmbDia);

        JPanel centro = new JPanel(new FlowLayout(FlowLayout.CENTER));
        barra = new BarraOcupacion();
        centro.add(barra);

        JPanel abajo = new JPanel(new GridLayout(2, 1));
        lblDetalle = new JLabel("", SwingConstants.CENTER);
        JLabel lblLeyenda = new JLabel(
                "Verde: menos del 50%     Naranja: del 50% al 79%     Rojo: 80% o más",
                SwingConstants.CENTER);
        abajo.add(lblDetalle);
        abajo.add(lblLeyenda);

        add(arriba, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        actualizar();
    }

    public void actualizar() {
        Actividad actividad = (Actividad) cmbActividad.getSelectedItem();
        String dia = (String) cmbDia.getSelectedItem();

        int ocupadas = gimnasio.getPlazasOcupadas(actividad, dia);
        int porcentaje = gimnasio.getPorcentajeOcupacion(actividad, dia);

        lblDetalle.setText(actividad.getNombre() + " - " + dia + ": "
                + ocupadas + " de " + actividad.getAforoMax() + " plazas ocupadas");
        barra.setPorcentaje(porcentaje);
    }
}