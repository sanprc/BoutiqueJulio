package dao;

import clases.Conexion;
import dao.validaciones.ProductoValidacion;
import dominio.Producto;
import java.util.ArrayList;
import puertos.IProducto;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class ProductoDAO implements IProducto {

    @Override
    public boolean crear(Producto objeto) {

        if (!ProductoValidacion.ValidarProducto(objeto)) {
            return false;
        }

        if (!ValidarDuplicado(objeto)) {
            return false;
        }

        String sql = "INSERT INTO producto(codigo, nombre, marca, categoria, talla, color, descripcion, precio, stock, id_proveedor, imagen) values(?,?,?,?,?,?,?,?,?,?,?)";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            AsignarParametros(ps, objeto);

            ps.executeUpdate();

            return true;

        }catch(SQLException e){
            String mensaje;

            switch(e.getErrorCode()){
                case 1062:
                    mensaje = "El codigo del producto ya existe!";
                    break;
                default:
                    mensaje = e.getMessage();
            }

            MostrarError(mensaje);

            return false;
        }
    }

    @Override
    public boolean actualizar(Producto objeto) {

        if (!ProductoValidacion.ValidarProducto(objeto)) {
            return false;
        }

        if (!ValidarExistencia(objeto.getId())) {
            return false;
        }

        if (!ValidarDuplicado(objeto)) {
            return false;
        }

        String sql = "UPDATE producto SET codigo = ?, nombre = ?, marca = ?, categoria = ?, talla = ?, color = ?, descripcion = ?, precio = ?, stock = ?, id_proveedor = ?, imagen = ? WHERE id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            AsignarParametros(ps, objeto);
            ps.setInt(12, objeto.getId());

            int fila = ps.executeUpdate();

            if (fila > 0) {
                return true;
            }else{
                MostrarError("El producto que desea actualizar no esta registrado!");
                return false;
            }

        }catch(SQLException e){
            String mensaje;

            switch(e.getErrorCode()){
                case 1062:
                    mensaje = "El codigo del producto ya existe!";
                    break;
                default:
                    mensaje = e.getMessage();
            }

            MostrarError(mensaje);

            return false;
        }
    }

    private void AsignarParametros(PreparedStatement ps, Producto objeto) throws SQLException {
        ps.setString(1, objeto.getCodigo().trim());
        ps.setString(2, objeto.getNombre().trim());
        ps.setString(3, objeto.getMarca().trim());
        ps.setString(4, objeto.getCategoria());
        ps.setString(5, objeto.getTalla());
        ps.setString(6, objeto.getColor().trim());
        ps.setString(7, objeto.getDescripcion() == null ? "" : objeto.getDescripcion().trim());
        ps.setDouble(8, objeto.getPrecio());
        ps.setInt(9, objeto.getStock());

        if (objeto.getIdProveedor() > 0) {
            ps.setInt(10, objeto.getIdProveedor());
        }else{
            ps.setNull(10, Types.INTEGER);
        }

        ps.setString(11, objeto.getImagen());
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setInt(1, id);

            int fila = ps.executeUpdate();

            if (fila > 0) {
                return true;
            }else{
                MostrarError("El id del producto no esta registrado!");
                return false;
            }

        }catch(SQLException e){
            MostrarError(e.getMessage());
            return false;
        }
    }

    @Override
    public Producto buscarPorId(int id) {
        String sql = "SELECT p.id, p.codigo, p.nombre, p.marca, p.categoria, p.talla, p.color, p.descripcion, p.precio, p.stock, p.id_proveedor, pr.empresa, p.imagen FROM producto p LEFT JOIN proveedor pr ON p.id_proveedor = pr.id WHERE p.id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return CrearDesdeFila(rs);
            }else{
                return null;
            }

        }catch(SQLException e){
            MostrarError(e.getMessage());
            return null;
        }
    }

    @Override
    public ArrayList<Producto> listar() {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.id, p.codigo, p.nombre, p.marca, p.categoria, p.talla, p.color, p.descripcion, p.precio, p.stock, p.id_proveedor, pr.empresa, p.imagen FROM producto p LEFT JOIN proveedor pr ON p.id_proveedor = pr.id";

        try(Connection con = AbrirConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
           ){

            while(rs.next()){
                lista.add(CrearDesdeFila(rs));
            }

        }catch(SQLException e){
            MostrarError(e.getMessage());
        }

        return lista;
    }

    private Producto CrearDesdeFila(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id"),
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getString("marca"),
                rs.getString("categoria"),
                rs.getString("talla"),
                rs.getString("color"),
                rs.getString("descripcion"),
                rs.getDouble("precio"),
                rs.getInt("stock"),
                rs.getInt("id_proveedor"),
                rs.getString("empresa") == null ? "Sin proveedor" : rs.getString("empresa"),
                rs.getString("imagen")
        );
    }

    private boolean ValidarDuplicado(Producto entidad){

        String sql = "SELECT id FROM producto WHERE codigo = ? AND id <> ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getCodigo().trim());
            ps.setInt(2, entidad.getId());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                MostrarError("Ya existe un producto registrado con ese codigo!");
                return false;
            }

            return true;

        }catch(SQLException e){
            MostrarError(e.getMessage());
            return false;
        }
    }
    private boolean ValidarExistencia(int id){

        String sql = "SELECT id FROM producto WHERE id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }else{
                MostrarError("El producto que desea actualizar no esta registrado!");
                return false;
            }

        }catch(SQLException e){
            MostrarError(e.getMessage());
            return false;
        }
    }

    private Connection AbrirConexion() throws SQLException {
        Connection con = Conexion.getConnection();

        if (con == null) {
            throw new SQLException("No se pudo conectar con la base de datos. Verifique que MySQL este encendido y que los datos de conexion sean correctos!");
        }

        return con;
    }

    private void MostrarError(String mensaje){
        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Error!",
                JOptionPane.ERROR_MESSAGE
        );
    }

}
