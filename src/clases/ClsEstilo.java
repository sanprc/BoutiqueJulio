package clases;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class ClsEstilo {

    public static final Color FONDO = new Color(218, 232, 255);
    public static final Color AZUL = new Color(28, 56, 112);
    public static final Color ACENTO = new Color(96, 136, 206);
    public static final Color SELECCION = new Color(186, 206, 245);
    public static final Color REJILLA = new Color(176, 196, 235);

    public static void fondoConLogo(JInternalFrame ventana, Container contenido){

        final Image logo = new ImageIcon(ClsEstilo.class.getResource("/imagenes/fondo logo.png")).getImage();

        JPanel panelFondo = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int lado = Math.min(getWidth(), getHeight());
                g.drawImage(logo, (getWidth() - lado) / 2, (getHeight() - lado) / 2, lado, lado, this);
            }
        };

        panelFondo.setBackground(FONDO);
        contenido.setBackground(FONDO);
        ((JComponent) contenido).setOpaque(false);
        panelFondo.add(contenido, BorderLayout.CENTER);
        ventana.setContentPane(panelFondo);
    }

    public static void estilizarTabla(JTable tabla, JScrollPane scroll){

        tabla.setBackground(Color.WHITE);
        tabla.setSelectionBackground(SELECCION);
        tabla.setSelectionForeground(AZUL);
        tabla.setGridColor(REJILLA);
        tabla.setRowHeight(35);
        tabla.setOpaque(false);

        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL));

        DefaultTableCellRenderer encabezado = new DefaultTableCellRenderer();
        encabezado.setBackground(AZUL);
        encabezado.setForeground(Color.WHITE);
        encabezado.setFont(new Font("Segoe UI", Font.BOLD, 13));
        encabezado.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tabla.getColumnModel().getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setHeaderRenderer(encabezado);
        }
    }

    public static void ocultarColumna(JTable tabla, int indice){
        tabla.getColumnModel().getColumn(indice).setMinWidth(0);
        tabla.getColumnModel().getColumn(indice).setPreferredWidth(0);
        tabla.getColumnModel().getColumn(indice).setMaxWidth(0);
    }

    public static void estilizarBoton(JButton boton, Color fondo){
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBackground(fondo);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBorder(BorderFactory.createLineBorder(ACENTO, 2));
        boton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

}
