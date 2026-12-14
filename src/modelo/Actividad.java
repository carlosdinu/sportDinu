/**
 * Representa una actividad dirigida del gimnasio (Yoga, Spinning...)
 * con su aforo máximo de plazas por día.
 * @author Carlos Dinu
 */

package modelo;

public class Actividad {
	private String nombre;
	private int aforoMax;

	public Actividad(String nombre, int aforoMax) {
		this.nombre = nombre;
		this.aforoMax = aforoMax;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getAforoMax() {
		return aforoMax;
	}

	public void setAforoMax(int aforoMax) {
		this.aforoMax = aforoMax;
	}

	@Override
	public String toString() {
		return nombre;
	}

}