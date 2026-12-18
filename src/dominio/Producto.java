package dominio;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class Producto {

    private int id;
    private String codigo;
    private String nombre;
    private String marca;
    private String categoria;
    private String talla;
    private String color;
    private String descripcion;
    private double precio;
    private int stock;
    private int idProveedor;
    private String proveedor;
    private String imagen;

    public Producto(int id, String codigo, String nombre, String marca, String categoria, String talla, String color,
                    String descripcion, double precio, int stock, int idProveedor, String proveedor, String imagen) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.talla = talla;
        this.color = color;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.idProveedor = idProveedor;
        this.proveedor = proveedor;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTalla() {
        return talla;
    }

    public String getColor() {
        return color;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public String getProveedor() {
        return proveedor;
    }

    public String getImagen() {
        return imagen;
    }

}
