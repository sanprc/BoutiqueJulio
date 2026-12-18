package puertos;

import java.util.ArrayList;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public interface Icruds<T> {
    boolean crear(T objeto);
    boolean actualizar(T objeto);
    boolean eliminar(int id);
    T buscarPorId(int id);
    ArrayList<T> listar();
}
