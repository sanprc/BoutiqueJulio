package dao;

import clases.Conexion;
import dao.validaciones.ProveedorValidacion;
import dominio.Proveedor;
import java.util.ArrayList;
import puertos.IProveedor;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class ProveedorDAO implements IProveedor {

    @Override
    public boolean crear(Proveedor objeto) {

        if (!ProveedorValidacion.ValidarProveedor(objeto)) {
            return false;
        }

        if (!ValidarDuplicado(objeto)) {
            return false;
        }

        if (PersonaDAO.GenerarPersona(objeto)) {
            return CrearProveedor(objeto);
        }else{
            return false;
        }
    }

    private boolean CrearProveedor(Proveedor entidad){

        String sql = "INSERT INTO proveedor(empresa, tipo_proveedor, telefono, correo, direccion, activo, cedula) values(?,?,?,?,?,?,?)";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getEmpresa().trim());
            ps.setString(2, entidad.getTipoProveedor());
            ps.setString(3, entidad.getTelefono());
            ps.setString(4, entidad.getCorreo().trim().toLowerCase());
            ps.setString(5, entidad.getDireccion().trim());
            ps.setBoolean(6, entidad.isActivo());
            ps.setString(7, entidad.getCedula());

            ps.executeUpdate();

            return true;

        }catch(SQLException e){
            String mensaje;

            switch(e.getErrorCode()){
                case 1062:
                    mensaje = "La cédula, la empresa o el correo ya existen!";
                    break;
                default:
                    mensaje = e.getMessage();
            }

            MostrarError(mensaje);

            return false;
        }
    }

    @Override
    public boolean actualizar(Proveedor objeto) {

        if (!ProveedorValidacion.ValidarProveedor(objeto)) {
            return false;
        }

        if (!ValidarExistencia(objeto.getId())) {
            return false;
        }

        if (!ValidarDuplicado(objeto)) {
            return false;
        }

        if (PersonaDAO.GenerarPersona(objeto)) {
            return ActualizarProveedor(objeto);
        }else{
            return false;
        }
    }

    private boolean ActualizarProveedor(Proveedor entidad){

        String sql = "UPDATE proveedor SET empresa = ?, tipo_proveedor = ?, telefono = ?, correo = ?, direccion = ?, activo = ?, cedula = ? WHERE id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getEmpresa().trim());
            ps.setString(2, entidad.getTipoProveedor());
            ps.setString(3, entidad.getTelefono());
            ps.setString(4, entidad.getCorreo().trim().toLowerCase());
            ps.setString(5, entidad.getDireccion().trim());
            ps.setBoolean(6, entidad.isActivo());
            ps.setString(7, entidad.getCedula());
            ps.setInt(8, entidad.getId());

            int fila = ps.executeUpdate();

            if (fila > 0) {
                return true;
            }else{
                MostrarError("El proveedor que desea actualizar no esta registrado!");
                return false;
            }

        }catch(SQLException e){
            String mensaje;

            switch(e.getErrorCode()){
                case 1062:
                    mensaje = "La cédula, la empresa o el correo ya existen!";
                    break;
                default:
                    mensaje = e.getMessage();
            }

            MostrarError(mensaje);

            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM proveedor WHERE id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setInt(1, id);

            int fila = ps.executeUpdate();

            if (fila > 0) {
                return true;
            }else{
                MostrarError("El id del proveedor no esta registrado!");
                return false;
            }

        }catch(SQLException e){
            MostrarError(e.getMessage());
            return false;
        }
    }

    @Override
    public Proveedor buscarPorId(int id) {
        String sql = "select c.id, c.empresa, c.tipo_proveedor, c.telefono, c.correo, c.direccion, c.activo, c.cedula, p.nombre, p.apellidos from proveedor c inner join persona p on c.cedula = p.cedula WHERE c.id = ?";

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
    public ArrayList<Proveedor> listar() {
        ArrayList<Proveedor> lista = new ArrayList<>();
        String sql = "select c.id, c.empresa, c.tipo_proveedor, c.telefono, c.correo, c.direccion, c.activo, c.cedula, p.nombre, p.apellidos from proveedor c inner join persona p on c.cedula = p.cedula";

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

    private Proveedor CrearDesdeFila(ResultSet rs) throws SQLException {
        return new Proveedor(
                rs.getInt("id"),
                rs.getString("empresa"),
                rs.getString("tipo_proveedor"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getString("direccion"),
                rs.getBoolean("activo"),
                rs.getString("cedula"),
                rs.getString("nombre"),
                rs.getString("apellidos")
        );
    }

    private boolean ValidarDuplicado(Proveedor entidad){

        String sql = "SELECT cedula, empresa, correo FROM proveedor WHERE (cedula = ? OR empresa = ? OR correo = ?) AND id <> ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getCedula());
            ps.setString(2, entidad.getEmpresa().trim());
            ps.setString(3, entidad.getCorreo().trim().toLowerCase());
            ps.setInt(4, entidad.getId());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                if (rs.getString("cedula").equals(entidad.getCedula())) {
                    MostrarError("Ya existe un proveedor registrado con esa cédula!");
                }else if (rs.getString("empresa").equalsIgnoreCase(entidad.getEmpresa().trim())) {
                    MostrarError("Ya existe un proveedor registrado con ese nombre de empresa!");
                }else{
                    MostrarError("Ya existe un proveedor registrado con ese correo!");
                }

                return false;
            }

            return true;

        }catch(SQLException e){
            MostrarError(e.getMessage());
            return false;
        }
    }

    private boolean ValidarExistencia(int id){

        String sql = "SELECT id FROM proveedor WHERE id = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }else{
                MostrarError("El proveedor que desea actualizar no esta registrado!");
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
