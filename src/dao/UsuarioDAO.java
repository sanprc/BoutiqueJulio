package dao;

import clases.ClsEncriptar;
import clases.ClsGlobales;
import clases.Conexion;
import dao.validaciones.UsuarioValidacion;
import dominio.Usuario;
import java.util.ArrayList;
import puertos.Iautenticacion;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class UsuarioDAO implements Iautenticacion {

    @Override
    public boolean ValidarAcceso(Usuario u) {

        String sql = "SELECT * FROM usuarios WHERE correo = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
           ){

            ps.setString(1, u.getCorreo());
            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                String salt = rs.getString("salt");
                String claveEncriptada = ClsEncriptar.encriptaSHA256(u.getClave(), salt);

                if(!claveEncriptada.equals(rs.getString("clave"))){
                    throw new SQLException("Los datos de acceso son incorrectos","LAcceso",2);
                }

                if(!rs.getBoolean("activo")){
                    throw new SQLException("Su usuario esta inactivo", "LInactivo",3);
                }

                ClsGlobales.usuarioGlobal = new Usuario(
                        rs.getString("correo")
                );

                return true;

            }else{
                throw new SQLException("El correo no exite", "LEmail",1);
            }

        }catch(SQLException e){

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }

    @Override
    public boolean Registrar(Usuario u, String confirmar) {

        if (!UsuarioValidacion.ValidarRegistro(u, confirmar)) {
            return false;
        }

        u.setSalt(ClsEncriptar.generarSalt());
        u.setClave(ClsEncriptar.encriptaSHA256(confirmar, u.getSalt()));

        String sql = "INSERT INTO usuarios(nombre, telefono, correo, clave, salt, pregunta, respuesta) values(?,?,?,?,?,?,?)";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
           ){

            ps.setString(1, u.getNombreCompleto().trim());
            ps.setString(2, u.getTelefono());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getClave());
            ps.setString(5, u.getSalt());
            ps.setString(6, u.getPregunta());
            ps.setString(7, u.getRespuesta().trim().toLowerCase());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Usuario creado con éxito!"
            );

            return true;

        }catch(SQLException e){

            String mensaje;

            switch(e.getErrorCode()){
                case 1062:
                    mensaje = "El correo electrónico ya existe!";
                    break;
                default:
                    mensaje = e.getMessage();
            }

            JOptionPane.showMessageDialog(
                    null,
                    mensaje,
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }

    @Override
    public ArrayList<Usuario> Listar() {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, telefono, correo, activo FROM usuarios";

        try(Connection con = AbrirConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                lista.add(
                    new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getBoolean("activo")
                    )
                );
            }

        }catch(SQLException e){
            JOptionPane.showMessageDialog(
                    null,
                    "Hubo un error al cargar los datos de usuario!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return lista;
    }

    @Override
    public String ObtenerPregunta(String correo) {

        String sql = "SELECT pregunta FROM usuarios WHERE correo = ?";

        try(
                Connection con = AbrirConexion();
                PreparedStatement ps = con.prepareStatement(sql);
           ){

            ps.setString(1, correo.trim().toLowerCase());
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                throw new SQLException("No existe un usuario registrado con ese correo!");
            }

            String pregunta = rs.getString("pregunta");

            if (pregunta == null || pregunta.isEmpty()) {
                throw new SQLException("Este usuario no tiene una pregunta de seguridad registrada!");
            }

            return pregunta;

        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    @Override
    public boolean RecuperarClave(String correo, String respuesta) {

        String sqlConsulta = "SELECT respuesta FROM usuarios WHERE correo = ?";
        String sqlUpdate = "UPDATE usuarios SET clave = ?, salt = ? WHERE correo = ?";

        try(Connection con = AbrirConexion()){

            String guardada;

            try(PreparedStatement ps = con.prepareStatement(sqlConsulta)){
                ps.setString(1, correo.trim().toLowerCase());
                ResultSet rs = ps.executeQuery();

                if (!rs.next()) {
                    throw new SQLException("No existe un usuario registrado con ese correo!");
                }

                guardada = rs.getString("respuesta");
            }

            if (guardada == null || !guardada.equalsIgnoreCase(respuesta.trim())) {
                throw new SQLException("La respuesta de seguridad es incorrecta!");
            }

            String claveTemporal = ClsEncriptar.generarSalt() + ClsEncriptar.generarSalt();
            String salt = ClsEncriptar.generarSalt();
            String claveEncriptada = ClsEncriptar.encriptaSHA256(claveTemporal, salt);

            try(PreparedStatement ps = con.prepareStatement(sqlUpdate)){
                ps.setString(1, claveEncriptada);
                ps.setString(2, salt);
                ps.setString(3, correo.trim().toLowerCase());
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Su contraseña temporal es: " + claveTemporal + "\nInicie sesión con ella y no olvide cambiarla.",
                    "Contraseña restablecida",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return true;

        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE);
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

}
