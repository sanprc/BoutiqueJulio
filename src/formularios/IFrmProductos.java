package formularios;

import clases.ClsEstilo;
import clases.ClsImagen;
import dao.ProductoDAO;
import dominio.Producto;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import puertos.IProducto;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class IFrmProductos extends javax.swing.JInternalFrame {

    ArrayList<Producto> lista = new ArrayList<Producto>();
    IProducto cruds = new ProductoDAO();
    private int id = 0;

    private JLabel lblTitulo = new JLabel("Mantenimiento de productos");
    private JLabel lblBuscar = new JLabel("Buscar");
    private JTextField txtBuscar = new JTextField();
    private JButton btnEliminar = new JButton("   Eliminar");
    private JButton bntActualizar = new JButton("   Actualizar");
    private JButton btnAgregar = new JButton("   Agregar producto");
    private JLabel lblResumen = new JLabel(" ");
    private JTable tblDatos = new JTable();
    private JScrollPane jScrollPane1 = new JScrollPane();

    public IFrmProductos() {
        this.armarPantalla();
        this.LlenarLista();
    }

    private void armarPantalla(){

        this.setPreferredSize(new java.awt.Dimension(1163, 687));

        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(ClsEstilo.AZUL);
        lblTitulo.setIcon(new ImageIcon(getClass().getResource("/imagenes/titulo_producto.png")));

        lblBuscar.setForeground(ClsEstilo.AZUL);
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtBuscar.setBorder(BorderFactory.createLineBorder(ClsEstilo.ACENTO, 2));
        txtBuscar.setPreferredSize(new java.awt.Dimension(220, 36));
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        btnEliminar.setIcon(new ImageIcon(getClass().getResource("/imagenes/cond_delete.png")));
        bntActualizar.setIcon(new ImageIcon(getClass().getResource("/imagenes/cond_edit.png")));
        btnAgregar.setIcon(new ImageIcon(getClass().getResource("/imagenes/cond_add.png")));
        JButton[] botones = { btnEliminar, bntActualizar, btnAgregar };
        for (JButton b : botones) {
            ClsEstilo.estilizarBoton(b, ClsEstilo.AZUL);
            b.setPreferredSize(new java.awt.Dimension(b == btnAgregar ? 180 : 125, 40));
        }
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        bntActualizar.addActionListener(this::bntActualizarActionPerformed);
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        tblDatos.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Foto", "Codigo", "Nombre", "Marca", "Categoria", "Talla", "Precio", "Stock", "Proveedor" }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, javax.swing.Icon.class, java.lang.String.class, java.lang.String.class, java.lang.String.class,
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        tblDatos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDatosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDatos);
        ClsEstilo.estilizarTabla(tblDatos, jScrollPane1);
        tblDatos.setRowHeight(64);
        ClsEstilo.ocultarColumna(tblDatos, 0);
        tblDatos.getColumnModel().getColumn(1).setPreferredWidth(70);
        tblDatos.getColumnModel().getColumn(1).setMaxWidth(80);
        tblDatos.getColumnModel().getColumn(3).setPreferredWidth(170);
        tblDatos.getColumnModel().getColumn(9).setPreferredWidth(170);
        tblDatos.getColumnModel().getColumn(6).setPreferredWidth(50);
        tblDatos.getColumnModel().getColumn(8).setPreferredWidth(50);

        tblDatos.getColumnModel().getColumn(8).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada, boolean foco, int fila, int columna) {
                Component c = super.getTableCellRendererComponent(tabla, valor, seleccionada, foco, fila, columna);
                int stock = Integer.parseInt(valor.toString());
                c.setForeground(stock <= 3 ? new Color(200, 40, 40) : ClsEstilo.AZUL);
                c.setFont(c.getFont().deriveFont(stock <= 3 ? Font.BOLD : Font.PLAIN));
                setHorizontalAlignment(CENTER);
                return c;
            }
        });

        lblResumen.setForeground(ClsEstilo.AZUL);
        lblResumen.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JPanel panelBuscar = new JPanel(new BorderLayout(0, 4));
        panelBuscar.setOpaque(false);
        panelBuscar.add(lblBuscar, BorderLayout.NORTH);
        panelBuscar.add(txtBuscar, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelBotones.setOpaque(false);
        panelBotones.add(btnEliminar);
        panelBotones.add(bntActualizar);
        panelBotones.add(btnAgregar);

        JPanel panelFila = new JPanel(new BorderLayout());
        panelFila.setOpaque(false);
        panelFila.add(panelBuscar, BorderLayout.WEST);
        panelFila.add(panelBotones, BorderLayout.EAST);

        JPanel panelNorte = new JPanel(new BorderLayout(0, 14));
        panelNorte.setOpaque(false);
        panelNorte.add(lblTitulo, BorderLayout.NORTH);
        panelNorte.add(panelFila, BorderLayout.CENTER);

        JPanel contenido = new JPanel(new BorderLayout(0, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(26, 16, 14, 14));
        contenido.add(panelNorte, BorderLayout.NORTH);
        contenido.add(jScrollPane1, BorderLayout.CENTER);
        contenido.add(lblResumen, BorderLayout.SOUTH);

        ClsEstilo.fondoConLogo(this, contenido);

        pack();
    }

    public void LlenarLista(){
        this.txtBuscar.setText("");
        this.id = 0;
        this.LlenarLista(true, "");
    }

    public void LlenarLista(boolean recargar, String buscar){

        DefaultTableModel modelo = (DefaultTableModel) this.tblDatos.getModel();
        modelo.setRowCount(0);

        if (lista.size() == 0 || recargar){
            lista = cruds.listar();
        }

        int mostrados = 0;
        int stockBajo = 0;
        double valorInventario = 0;

        for(Producto entidad : lista) {

            boolean encontrado = true;

            if (!buscar.isEmpty()) {
                buscar = buscar.toLowerCase();
                if (
                        !String.valueOf(entidad.getId()).contains(buscar) &&
                        !entidad.getCodigo().toLowerCase().contains(buscar) &&
                        !entidad.getNombre().toLowerCase().contains(buscar) &&
                        !entidad.getMarca().toLowerCase().contains(buscar) &&
                        !entidad.getCategoria().toLowerCase().contains(buscar) &&
                        !entidad.getTalla().toLowerCase().contains(buscar) &&
                        !entidad.getColor().toLowerCase().contains(buscar) &&
                        !entidad.getProveedor().toLowerCase().contains(buscar)
                   ) {
                    encontrado = false;
                }
            }

            if (encontrado) {

                ImageIcon foto = ClsImagen.cargar(entidad.getImagen(), 56, 56);

                if (foto == null) {
                    foto = new ImageIcon(getClass().getResource("/imagenes/sin_foto.png"));
                }

                Object[] fila = new Object[]{
                    entidad.getId(),
                    foto,
                    entidad.getCodigo(),
                    entidad.getNombre(),
                    entidad.getMarca(),
                    entidad.getCategoria(),
                    entidad.getTalla(),
                    String.format("\u20A1%,.0f", entidad.getPrecio()),
                    entidad.getStock(),
                    entidad.getProveedor()
                };
                modelo.addRow(fila);

                mostrados++;
                valorInventario += entidad.getPrecio() * entidad.getStock();
                if (entidad.getStock() <= 3) {
                    stockBajo++;
                }
            }
        }

        this.lblResumen.setText("Productos: " + mostrados
                + "     Con stock bajo (3 o menos): " + stockBajo
                + "     Valor del inventario: " + String.format("\u20A1%,.0f", valorInventario));
    }

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {
        this.LlenarLista(false, this.txtBuscar.getText());
    }

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {
        FrmAdministrarProducto fAproducto = new FrmAdministrarProducto(0);
        fAproducto.setVisible(true);
    }

    private void tblDatosMouseClicked(java.awt.event.MouseEvent evt) {
        int fila = this.tblDatos.rowAtPoint(evt.getPoint());

        if (fila >= 0) {
            this.id = Integer.parseInt(this.tblDatos.getValueAt(fila, 0).toString());
        }
    }

    private void bntActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.id > 0) {
            FrmAdministrarProducto fAproducto = new FrmAdministrarProducto(this.id);
            fAproducto.setVisible(true);
        }else{
            JOptionPane.showMessageDialog(
                    null,
                    "Por favor seleccione algun producto!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.id > 0) {

            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    "¿Esta seguro que desea eliminar el producto con el id: " + this.id + "?",
                    "Confirmar!",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcion == JOptionPane.YES_OPTION) {
                boolean eliminado = cruds.eliminar(id);

                if (eliminado) {
                    JOptionPane.showMessageDialog(
                        null,
                        "El producto se elimino correctamente!",
                        "Exito!",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    this.LlenarLista();
                }
            }

        }else{
            JOptionPane.showMessageDialog(
                    null,
                    "Por favor seleccione algun producto!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

}
