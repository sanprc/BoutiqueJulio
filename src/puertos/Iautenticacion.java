package puertos;

import dominio.Usuario;
import java.util.ArrayList;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public interface Iautenticacion {
    boolean Registrar(Usuario u, String confirmar);
    boolean ValidarAcceso(Usuario u);
    ArrayList<Usuario> Listar();
    String ObtenerPregunta(String correo);
    boolean RecuperarClave(String correo, String respuesta);
}
