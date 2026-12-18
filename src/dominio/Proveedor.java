package dominio;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class Proveedor extends Persona {

    private int id;
    private String empresa;
    private String tipoProveedor;
    private String telefono;
    private String correo;
    private String direccion;
    private boolean activo;

    public Proveedor(int id, String empresa, String tipoProveedor, String telefono, String correo, String direccion, boolean activo, String cedula, String nombre, String apellidos) {
        super(cedula, nombre, apellidos);
        this.id = id;
        this.empresa = empresa;
        this.tipoProveedor = tipoProveedor;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public String getEmpresa() {
        return empresa;
    }

    public String getTipoProveedor() {
        return tipoProveedor;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public boolean isActivo() {
        return activo;
    }

    @Override
    public String toString() {
        return empresa;
    }

}
