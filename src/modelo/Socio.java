/**
 * Representa a un socio del gimnasio con su nombre, apellidos, teléfono,
 * edad y tipo de cuota (Básica, Completa o Estudiante).
 * @author Carlos Dinu
 */

package modelo;

public class Socio {

    private String nombre;
    private String apellidos;
    private String telefono;
    private int edad;
    private String cuota;

    public Socio(String nombre, String apellidos, String telefono, int edad, String cuota) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.edad = edad;
        this.cuota = cuota;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getEdad() {
        return edad;
    }

    public String getCuota() {
        return cuota;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCuota(String cuota) {
        this.cuota = cuota;
    }
    
    @Override
    public String toString() {
        return getNombreCompleto();
    }
}