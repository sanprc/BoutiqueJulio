package dao.validaciones;

import dominio.Proveedor;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class ProveedorValidacion {

    public static boolean ValidarProveedor(Proveedor c){
        try{

            if (c.getCedula() == null || c.getCedula().trim().isEmpty() ||
                c.getNombre() == null || c.getNombre().trim().isEmpty() ||
                c.getApellidos() == null || c.getApellidos().trim().isEmpty() ||
                c.getEmpresa() == null || c.getEmpresa().trim().isEmpty() ||
                c.getTipoProveedor() == null || c.getTipoProveedor().trim().isEmpty() ||
                c.getTelefono() == null || c.getTelefono().trim().isEmpty() ||
                c.getCorreo() == null || c.getCorreo().trim().isEmpty() ||
                c.getDireccion() == null || c.getDireccion().trim().isEmpty()) {
                throw new Exception("Por favor llene todos los campos solicitados!");
            }

            if (!c.getCedula().matches("\\d-\\d{4}-\\d{4}") ||
                !c.getTelefono().matches("\\d{4}-\\d{4}")) {
                throw new Exception("La cedula y el telefono deben estar completos!");
            }

            if (!c.getCorreo().trim().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
                throw new Exception("El correo electronico no tiene un formato valido!");
            }

            if (c.getEmpresa().trim().length() > 100) {
                throw new Exception("El nombre de la empresa no puede tener mas de 100 caracteres!");
            }

            if (c.getDireccion().trim().length() > 200) {
                throw new Exception("La direccion no puede tener mas de 200 caracteres!");
            }

            return true;
        }catch(Exception e){

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }
}
