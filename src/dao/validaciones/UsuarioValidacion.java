package dao.validaciones;

import dominio.Usuario;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class UsuarioValidacion {

    public static boolean ValidarRegistro(Usuario u, String confirmar){
        try{

            if (u.getNombreCompleto() == null || u.getNombreCompleto().trim().isEmpty() ||
                u.getTelefono() == null || u.getTelefono().trim().isEmpty() ||
                u.getCorreo().isEmpty() ||
                u.getClave().isEmpty() ||
                confirmar.isEmpty()) {
                throw new Exception("Debe llenar todos los datos solicitados!");
            }

            if (u.getNombreCompleto().trim().length() < 3) {
                throw new Exception("El nombre completo es muy corto!");
            }

            if (!u.getTelefono().matches("\\d{4}-\\d{4}")) {
                throw new Exception("El teléfono debe tener el formato ####-####!");
            }

            if (u.getPregunta() == null || u.getPregunta().trim().isEmpty() ||
                u.getRespuesta() == null || u.getRespuesta().trim().isEmpty()) {
                throw new Exception("Debe seleccionar una pregunta y escribir la respuesta de seguridad!");
            }

            if (!u.getCorreo().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
                throw new Exception("El correo electrónico no tiene un formato válido!");
            }

            if (!u.getClave().equals(confirmar)) {
                throw new Exception("Las contraseñas no coinciden!");
            }

            if (u.getClave().length() < 6) {
                throw new Exception("La contraseña debe tener minimo 6 caracteres!");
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
