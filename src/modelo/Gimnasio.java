/**
 * Guarda todos los datos del programa (socios, actividades y reservas) en listas.
 * También tiene los cálculos: plazas ocupadas y libres, totales para la gráfica,
 * porcentaje de ocupación y borrar un socio con sus reservas.
 * @author Carlos Dinu
 */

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
		cargarActividades();
	}

	private void cargarActividades() {
		actividades.add(new Actividad("Yoga", 20));
		actividades.add(new Actividad("Spinning", 15));
		actividades.add(new Actividad("Pilates", 12));
		actividades.add(new Actividad("CrossFit", 10));
		actividades.add(new Actividad("Zumba", 25));
		actividades.add(new Actividad("Boxeo", 8));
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

	public void eliminarSocio(Socio socio) {
		for (int i = reservas.size() - 1; i >= 0; i--) {
			if (reservas.get(i).getSocio() == socio) {
				reservas.remove(i);
			}
		}
		socios.remove(socio);
	}

	public int contarReservasSocio(Socio socio) {
		int contador = 0;
		for (Reserva r : reservas) {
			if (r.getSocio() == socio) {
				contador++;
			}
		}
		return contador;
	}

	public void annadirReserva(Reserva reserva) {
		reservas.add(reserva);
	}

	public void eliminarReserva(int posicion) {
		reservas.remove(posicion);
	}

	public int getPlazasOcupadas(Actividad actividad, String dia) {
		int total = 0;
		for (Reserva r : reservas) {
			if (r.getActividad() == actividad && r.getDia().equals(dia)) {
				total = total + r.getPlazas();
			}
		}
		return total;
	}

	public int getPlazasLibres(Actividad actividad, String dia) {
		return actividad.getAforoMax() - getPlazasOcupadas(actividad, dia);
	}

	public int getTotalPlazasActividad(Actividad actividad) {
		int total = 0;
		for (Reserva r : reservas) {
			if (r.getActividad() == actividad) {
				total = total + r.getPlazas();
			}
		}
		return total;
	}

	public int getPorcentajeOcupacion(Actividad actividad, String dia) {
		return getPlazasOcupadas(actividad, dia) * 100 / actividad.getAforoMax();
	}

}