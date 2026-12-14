/**
 * Pestaña 1: gestión de socios. Formulario, tabla y botones para dar de alta,
 * modificar y eliminar socios, con validación de campos vacíos y duplicados.
 * @author Carlos Dinu
 */

package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import modelo.Gimnasio;
import modelo.Socio;
import util.Util;

public class PanelSocios extends JPanel {

	private static final long serialVersionUID = 1L;

	private Gimnasio gimnasio;
	private List<Socio> socios;
	
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtTelefono;
	private JTextField txtEdad;
	private JComboBox<String> cmbCuota;
		
	private JTable tabla;
	private DefaultTableModel dtm;
	
    public PanelSocios(Gimnasio gimnasio) {
    	this.gimnasio = gimnasio;
        this.socios = gimnasio.getSocios();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(crearFormulario(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
        add(crearBotones(), BorderLayout.SOUTH);
        
        actualizarTabla();
    }
    
    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del socio"));

        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtEdad = new JTextField();
        cmbCuota = new JComboBox<String>(new String[] { "Básica", "Completa", "Estudiante" });

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);
        panel.add(new JLabel("Teléfono:"));
        panel.add(txtTelefono);
        panel.add(new JLabel("Edad:"));
        panel.add(txtEdad);
        panel.add(new JLabel("Cuota:"));
        panel.add(cmbCuota);
        return panel;
    }
    
    private JScrollPane crearTabla() {
        String[] columnas = { "Nombre", "Apellidos", "Teléfono", "Edad", "Cuota" };
        dtm = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(dtm);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    cargarSocioSeleccionado();
                }
            }
        });
        return new JScrollPane(tabla);
    }
    
    private JPanel crearBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        JButton btnAlta = new JButton("Alta");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                darAlta();
            }
        });
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificar();
            }
        });
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminar();
            }
        });
        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });

        panel.add(btnAlta);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);
        return panel;
    }
    
    private void darAlta() {
    	Socio nuevo = leerFormulario();
    	if (nuevo == null) {
    		return;
    	}
    	if (esDuplicado(nuevo, -1)) {
    		return;
    	}
    	
    	socios.add(nuevo);
    	actualizarTabla();
    	limpiarFormulario();
    }
    
    private void modificar() {
    	int fila = tabla.getSelectedRow();
    	
    	if (fila == -1) {
    		Util.mostrarError(this, "Selecciona un socio de la tabla para modificarlo");
    		return;
    	}
    	
    	Socio datos = leerFormulario();
        if (datos == null || esDuplicado(datos, fila)) {
            return;
        }
    	
    	Socio socio = socios.get(fila);
    	
    	socio.setNombre(datos.getNombre());
        socio.setApellidos(datos.getApellidos());
        socio.setTelefono(datos.getTelefono());
        socio.setEdad(datos.getEdad());
        socio.setCuota(datos.getCuota());
        
        actualizarTabla();
        limpiarFormulario();
    }
    
    private void eliminar() {
    	int fila = tabla.getSelectedRow();
    	if (fila == -1) {
    		Util.mostrarError(this, "Selecciona un socio para eliminarlo");
    		return;
    	}
    	
    	Socio socio = socios.get(fila);
    	int numReservas = gimnasio.contarReservasSocio(socio);
    	
    	String mensaje = "¿Eliminar a " + socio.getNombreCompleto() + "?";
    	if (numReservas > 0) {
    		mensaje = mensaje + "\nTambién se borrarán sus " + numReservas + " reservas.";
    	}
    	
    	boolean respuesta = Util.confirmar(this, mensaje);
    	if (respuesta) {
    		gimnasio.eliminarSocio(socio);
    		actualizarTabla();
    		limpiarFormulario();
    	}
    }
    
    private Socio leerFormulario() {
    	String nombre = txtNombre.getText().trim();
    	String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String textoEdad = txtEdad.getText().trim();
        String cuota = (String) cmbCuota.getSelectedItem();
        
        if (nombre.isEmpty() || apellidos.isEmpty() || telefono.isEmpty() || textoEdad.isEmpty()) {
            Util.mostrarError(this, "Todos los campos son obligatorios.");
            return null;
        }
        
        if (!telefono.matches("\\d{9}")) {
            Util.mostrarError(this, "El teléfono debe tener 9 dígitos.");
            return null;
        }
        
        int edad;
        try {
            edad = Integer.parseInt(textoEdad);
        } catch (NumberFormatException ex) {
            Util.mostrarError(this, "La edad debe ser un número.");
            return null;
        }
        
        if (edad < 14 || edad > 100) {
            Util.mostrarError(this, "La edad debe estar entre 14 y 100 años.");
            return null;
        }
        
        return new Socio(nombre, apellidos, telefono, edad, cuota);
    }
    
    private boolean esDuplicado(Socio s, int filaIgnorada) {
        for (int i = 0; i < socios.size(); i++) {
            if (i == filaIgnorada) {
                continue;
            }
            Socio otro = socios.get(i);
            if (otro.getTelefono().equals(s.getTelefono())) {
                Util.mostrarError(this, "Ya existe un socio con ese teléfono.");
                return true;
            }
            if (otro.getNombreCompleto().equalsIgnoreCase(s.getNombreCompleto())) {
                Util.mostrarError(this, "Ya existe un socio con ese nombre y apellidos.");
                return true;
            }
        }
        return false;
    }

    private void cargarSocioSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Socio s = socios.get(fila);
        txtNombre.setText(s.getNombre());
        txtApellidos.setText(s.getApellidos());
        txtTelefono.setText(s.getTelefono());
        txtEdad.setText(String.valueOf(s.getEdad()));
        cmbCuota.setSelectedItem(s.getCuota());
    }

    private void actualizarTabla() {
        dtm.setRowCount(0);
        for (Socio s : socios) {
            dtm.addRow(new Object[] {
                    s.getNombre(), s.getApellidos(), s.getTelefono(), s.getEdad(), s.getCuota() });
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEdad.setText("");
        cmbCuota.setSelectedIndex(0);
        tabla.clearSelection();
    }
}