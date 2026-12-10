package modelo;

import java.util.ArrayList;
import java.util.List;

public class Gimnasio {

	public static final String[] DIAS = {
			"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"
	};
	
	private List<Socio> socios;
	private List<Reserva> reservas;
	private List<Actividad> actividades;
	
	public Gimnasio() {
		socios = new ArrayList<Socio>();
		actividades = new ArrayList<Actividad>();
		reservas = new ArrayList<Reserva>();
	}

	public static String[] getDias() {
		return DIAS;
	}

	public List<Socio> getSocios() {
		return socios;
	}

	public List<Reserva> getReservas() {
		return reservas;
	}

	public List<Actividad> getActividades() {
		return actividades;
	}
	
}
