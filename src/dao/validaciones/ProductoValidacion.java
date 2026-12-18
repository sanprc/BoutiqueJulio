package dao.validaciones;

import dominio.Producto;
import javax.swing.JOptionPane;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class ProductoValidacion {

    public static boolean ValidarProducto(Producto p){

        try{

            if (p.getCodigo() == null || p.getCodigo().trim().isEmpty() ||
                p.getNombre() == null || p.getNombre().trim().isEmpty() ||
                p.getMarca() == null || p.getMarca().trim().isEmpty() ||
                p.getCategoria() == null || p.getCategoria().trim().isEmpty() ||
                p.getTalla() == null || p.getTalla().trim().isEmpty() ||
                p.getColor() == null || p.getColor().trim().isEmpty()) {
                throw new Exception("Por favor llene todos los campos solicitados!");
            }

            if (p.getCodigo().trim().length() > 20) {
                throw new Exception("El codigo no puede tener mas de 20 caracteres!");
            }

            if (p.getNombre().trim().length() > 100) {
                throw new Exception("El nombre no puede tener mas de 100 caracteres!");
            }

            if (p.getMarca().trim().length() > 50) {
                throw new Exception("La marca no puede tener mas de 50 caracteres!");
            }

            if (p.getColor().trim().length() > 30) {
                throw new Exception("El color no puede tener mas de 30 caracteres!");
            }

            if (p.getDescripcion() != null && p.getDescripcion().trim().length() > 255) {
                throw new Exception("La descripcion no puede tener mas de 255 caracteres!");
            }

            if (p.getPrecio() <= 0) {
                throw new Exception("El precio debe ser mayor a cero!");
            }

            if (p.getStock() < 0) {
                throw new Exception("El stock no puede ser negativo!");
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
