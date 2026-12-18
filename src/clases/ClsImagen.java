package clases;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class ClsImagen {
    public static final String CARPETA = "fotos";
    public static ImageIcon cargar(String ruta, int ancho, int alto){

        try{
            if (ruta == null || ruta.trim().isEmpty()) {
                return null;
            }

            File archivo = new File(ruta);

            if (!archivo.exists()) {
                return null;
            }

            BufferedImage original = ImageIO.read(archivo);

            if (original == null) {
                return null;
            }

            double escala = Math.min((double) ancho / original.getWidth(), (double) alto / original.getHeight());
            int nuevoAncho = Math.max(1, (int) (original.getWidth() * escala));
            int nuevoAlto = Math.max(1, (int) (original.getHeight() * escala));

            Image ajustada = original.getScaledInstance(nuevoAncho, nuevoAlto, Image.SCALE_SMOOTH);

            return new ImageIcon(ajustada);

        }catch(IOException e){
            return null;
        }
    }
    public static String copiarFoto(File origen) throws IOException {

        File carpeta = new File(CARPETA);

        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        String nombre = origen.getName();
        String extension = nombre.substring(nombre.lastIndexOf('.')).toLowerCase();

        String nuevoNombre = System.currentTimeMillis() + extension;

        File destino = new File(carpeta, nuevoNombre);
        Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);

        return CARPETA + "/" + nuevoNombre;
    }

}
