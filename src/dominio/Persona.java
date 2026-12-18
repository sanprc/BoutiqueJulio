package dominio;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class Persona {

    private String cedula;
    private String nombre;
    private String apellidos;

    public Persona(String cedula, String nombre, String apellidos) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

}
