/**
 * Pestaña 2: catálogo de actividades, formulario para reservar y tabla de reservas.
 * Controla el aforo y avisa con un JOptionPane si no quedan plazas suficientes.
 * @author Carlos Dinu
 */

package vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

import modelo.Actividad;
import modelo.Gimnasio;
import modelo.Reserva;
import modelo.Socio;
import util.Util;

public class PanelReservas extends JPanel {

	private static final long serialVersionUID = 1L;

	private Gimnasio gimnasio;
	private VentanaPrincipal ventana;

	private JComboBox<Socio> cmbSocio;
	private JComboBox<Actividad> cmbActividad;
	private JComboBox<String> cmbDia;
	private JSpinner spnPlazas;
	private JLabel lblLibres;

	private JTable tablaReservas;
	private DefaultTableModel dtmReservas;

	public PanelReservas(Gimnasio gimnasio, VentanaPrincipal ventana) {
		this.gimnasio = gimnasio;
		this.ventana = ventana;
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel arriba = new JPanel(new GridLayout(1, 2, 10, 0));
		arriba.add(crearCatalogo());
		arriba.add(crearFormulario());

		add(arriba, BorderLayout.NORTH);
		add(crearTablaReservas(), BorderLayout.CENTER);
		add(crearBotones(), BorderLayout.SOUTH);

		actualizarDatos();
	}

	private JScrollPane crearCatalogo() {
		String[] columnas = { "Actividad", "Aforo máximo (por día)" };
		DefaultTableModel dtmCatalogo = new DefaultTableModel(columnas, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};

		for (Actividad a : gimnasio.getActividades()) {
			dtmCatalogo.addRow(new Object[] { a.getNombre(), a.getAforoMax() });
		}

		JTable tablaCatalogo = new JTable(dtmCatalogo);
		JScrollPane scroll = new JScrollPane(tablaCatalogo);
		scroll.setBorder(BorderFactory.createTitledBorder("Catálogo de actividades"));
		scroll.setPreferredSize(new Dimension(300, 180));
		return scroll;
	}

	private JPanel crearFormulario() {
		JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
		panel.setBorder(BorderFactory.createTitledBorder("Nueva reserva"));

		cmbSocio = new JComboBox<Socio>();
		cmbActividad = new JComboBox<Actividad>();
		for (Actividad a : gimnasio.getActividades()) {
			cmbActividad.addItem(a);
		}
		cmbDia = new JComboBox<String>(Gimnasio.DIAS);
		spnPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
		lblLibres = new JLabel();

		ActionListener cambio = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarPlazasLibres();
			}
		};
		cmbActividad.addActionListener(cambio);
		cmbDia.addActionListener(cambio);

		panel.add(new JLabel("Socio:"));
		panel.add(cmbSocio);
		panel.add(new JLabel("Actividad:"));
		panel.add(cmbActividad);
		panel.add(new JLabel("Día:"));
		panel.add(cmbDia);
		panel.add(new JLabel("Plazas:"));
		panel.add(spnPlazas);
		panel.add(new JLabel("Plazas libres:"));
		panel.add(lblLibres);
		return panel;
	}

	private JScrollPane crearTablaReservas() {
		String[] columnas = { "Socio", "Actividad", "Día", "Plazas" };
		dtmReservas = new DefaultTableModel(columnas, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};

		tablaReservas = new JTable(dtmReservas);
		tablaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scroll = new JScrollPane(tablaReservas);
		scroll.setBorder(BorderFactory.createTitledBorder("Reservas realizadas"));
		return scroll;
	}

	private JPanel crearBotones() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

		JButton btnReservar = new JButton("Reservar");
		JButton btnEliminar = new JButton("Eliminar reserva");

		btnReservar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				reservar();
			}
		});
		btnEliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarReserva();
			}
		});

		panel.add(btnReservar);
		panel.add(btnEliminar);
		return panel;
	}

	private void reservar() {
		Socio socio = (Socio) cmbSocio.getSelectedItem();
		Actividad actividad = (Actividad) cmbActividad.getSelectedItem();
		String dia = (String) cmbDia.getSelectedItem();
		int plazas = (Integer) spnPlazas.getValue();

		if (socio == null) {
			Util.mostrarError(this, "Primero tienes que dar de alta algún socio.");
			return;
		}

		int libres = gimnasio.getPlazasLibres(actividad, dia);
		if (plazas > libres) {
			JOptionPane.showMessageDialog(this,
					"No hay plazas suficientes en " + actividad.getNombre() + " el " + dia + ".\n"
							+ "Plazas libres: " + libres,
					"Aforo completo", JOptionPane.WARNING_MESSAGE);
			return;
		}

		gimnasio.annadirReserva(new Reserva(socio, actividad, dia, plazas));
		actualizarTabla();
		actualizarPlazasLibres();
		ventana.refrescarPaneles();
		Util.mostrarInfo(this, "Reserva realizada correctamente.");
	}

	private void eliminarReserva() {
		int fila = tablaReservas.getSelectedRow();
		if (fila == -1) {
			Util.mostrarError(this, "Selecciona una reserva para eliminarla.");
			return;
		}

		boolean respuesta = Util.confirmar(this, "¿Eliminar la reserva seleccionada?");
		if (respuesta) {
			gimnasio.eliminarReserva(fila);
			actualizarTabla();
			actualizarPlazasLibres();
			ventana.refrescarPaneles();
		}
	}

	private void actualizarTabla() {
		dtmReservas.setRowCount(0);
		for (Reserva r : gimnasio.getReservas()) {
			dtmReservas.addRow(new Object[] {
					r.getSocio().getNombreCompleto(), r.getActividad().getNombre(), r.getDia(), r.getPlazas() });
		}
	}

	private void actualizarPlazasLibres() {
		Actividad actividad = (Actividad) cmbActividad.getSelectedItem();
		String dia = (String) cmbDia.getSelectedItem();
		int libres = gimnasio.getPlazasLibres(actividad, dia);
		lblLibres.setText(libres + " de " + actividad.getAforoMax());
	}

	public void actualizarDatos() {
		cmbSocio.removeAllItems();
		for (Socio s : gimnasio.getSocios()) {
			cmbSocio.addItem(s);
		}
		actualizarTabla();
		actualizarPlazasLibres();
	}
}