package dao;

import clases.Conexion;
import dominio.Persona;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class PersonaDAO {

    public static boolean GenerarPersona(Persona entidad){

        String sql = "SELECT * FROM persona WHERE cedula = ?";

        try(
                Connection con = Conexion.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getCedula());
            ResultSet rs = ps.executeQuery();

            boolean generado = false;

            if (rs.next()) {
                generado = EditarPersona(entidad);
            }else{
                generado = CrearPersona(entidad);
            }

            return generado;

        }catch(SQLException e){
            JOptionPane.showMessageDialog(
                    null,
                    "Hubo un error al consultar los datos de la persona!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
    }

    private static boolean CrearPersona(Persona entidad){

        String sql = "INSERT INTO persona(cedula, nombre, apellidos) values(?,?,?)";

        try(
                Connection con = Conexion.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getCedula());
            ps.setString(2, entidad.getNombre());
            ps.setString(3, entidad.getApellidos());

            ps.executeUpdate();

            return true;

        }catch(SQLException e){
            JOptionPane.showMessageDialog(
                    null,
                    "Hubo un error al guardar los datos de la persona!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
    }

    private static boolean EditarPersona(Persona entidad){

        String sql = "UPDATE persona SET nombre = ?, apellidos = ? WHERE cedula = ?";

        try(
                Connection con = Conexion.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
            ){

            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellidos());
            ps.setString(3, entidad.getCedula());

            ps.executeUpdate();

            return true;

        }catch(SQLException e){
            JOptionPane.showMessageDialog(
                    null,
                    "Hubo un error al actualizar los datos de la persona!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
    }
}
