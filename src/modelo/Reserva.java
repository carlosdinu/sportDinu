/**
 * Representa una reserva: qué socio reserva, en qué actividad,
 * qué día de la semana y cuántas plazas.
 * @author Carlos Dinu
 */

package modelo;

public class Reserva {

	private Socio socio;
	private Actividad actividad;
	private String dia;
	private int plazas;
	
	public Reserva(Socio socio, Actividad actividad, String dia, int plazas) {
		this.socio = socio;
		this.actividad = actividad;
		this.dia = dia;
		this.plazas = plazas;
	}

	public Socio getSocio() {
		return socio;
	}

	public Actividad getActividad() {
		return actividad;
	}

	public String getDia() {
		return dia;
	}

	public int getPlazas() {
		return plazas;
	}
	
}
