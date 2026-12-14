/**
 * Ventana principal (JFrame). Crea la barra de menú y el JTabbedPane con las
 * 4 pestañas, y se encarga de refrescarlas cuando cambian los datos.
 * @author Carlos Dinu
 */

package vista;

import javax.swing.JFrame;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import modelo.Gimnasio;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTabbedPane pestannas;
    private Gimnasio gimnasio;

    private PanelSocios panelSocios;
    private PanelReservas panelReservas;
    private PanelGraficas panelGraficas;
    private PanelOcupacion panelOcupacion;

    public VentanaPrincipal() {
        setTitle("Sport Dinu - Gestión del gimnasio");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearMenu();
        crearPestanas();
    }

    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenu menuAyuda = new JMenu("Ayuda");

        JMenuItem itemSalir = new JMenuItem("Salir");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");

        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });


        itemAcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(VentanaPrincipal.this,
                        "Sport Dinu\nGestión de socios, reservas y ocupación\nAutor: Carlos Dinu",
                        "Acerca de", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        menuArchivo.add(itemSalir);
        menuAyuda.add(itemAcercaDe);

        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);

        setJMenuBar(barraMenu);
    }

    private void crearPestanas() {
        pestannas = new JTabbedPane();
        gimnasio = new Gimnasio();

        panelSocios = new PanelSocios(gimnasio);
        panelReservas = new PanelReservas(gimnasio, this);
        panelGraficas = new PanelGraficas(gimnasio);
        panelOcupacion = new PanelOcupacion(gimnasio);

        pestannas.addTab("Socios", panelSocios);
        pestannas.addTab("Reservas", panelReservas);
        pestannas.addTab("Gráficas", panelGraficas);
        pestannas.addTab("Ocupación", panelOcupacion);

        pestannas.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                panelReservas.actualizarDatos();
                refrescarPaneles();
            }
        });

        add(pestannas);
    }

    public void refrescarPaneles() {
        panelGraficas.repaint();
        panelOcupacion.actualizar();
    }
}