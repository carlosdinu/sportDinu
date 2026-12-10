package vista;

import javax.swing.JFrame;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

import modelo.Gimnasio;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Clase VentanaPrincipal, aquí se crea la interfaz de la ventana
public class VentanaPrincipal extends JFrame {

    private JTabbedPane pestannas;
    private Gimnasio gimnasio;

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
        pestannas.addTab("Socios", new PanelSocios(gimnasio));
        pestannas.addTab("Reservas", new PanelReservas());
        pestannas.addTab("Gráficas", new PanelGraficas());
        pestannas.addTab("Ocupación", new PanelOcupacion());
        add(pestannas);
    }
}