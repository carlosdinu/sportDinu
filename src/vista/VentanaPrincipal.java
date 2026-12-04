package vista;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

/**
 * Ventana principal: barra de menú y panel de pestañas con las 4 pantallas.
 *
 * @author Carlos Dinu
 */
public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTabbedPane pestanas;

    public VentanaPrincipal() {
        setTitle("Sport Dinu - Gestión del gimnasio");
        setSize(900, 600);
        setLocationRelativeTo(null); // centrar en pantalla
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearMenu();
        crearPestanas();
    }

    /** Crea la barra de menú con Archivo y Ayuda. */
    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));
        menuArchivo.add(itemSalir);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
        itemAcercaDe.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Sport Dinu\nGestión de socios, reservas y ocupación\nAutor: Carlos Dinu",
                "Acerca de", JOptionPane.INFORMATION_MESSAGE));
        menuAyuda.add(itemAcercaDe);

        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);
        setJMenuBar(barraMenu);
    }

    /** Crea el JTabbedPane con las 4 pantallas obligatorias. */
    private void crearPestanas() {
        pestanas = new JTabbedPane();
        pestanas.addTab("Socios", new PanelSocios());
        pestanas.addTab("Reservas", new PanelReservas());
        pestanas.addTab("Gráficas", new PanelGraficas());
        pestanas.addTab("Ocupación", new PanelOcupacion());
        add(pestanas);
    }
}