package formularios;

import clases.ClsEstilo;
import dao.ProveedorDAO;
import dominio.Proveedor;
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
import puertos.IProveedor;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class IFrmProveedores extends javax.swing.JInternalFrame {

    ArrayList<Proveedor> lista = new ArrayList<Proveedor>();
    IProveedor cruds = new ProveedorDAO();
    private int id = 0;
    private JLabel lblTitulo = new JLabel("Mantenimiento de proveedores");
    private JLabel lblBuscar = new JLabel("Buscar");
    private JTextField txtBuscar = new JTextField();
    private JButton btnEliminar = new JButton("   Eliminar");
    private JButton bntActualizar = new JButton("   Actualizar");
    private JButton btnAgregar = new JButton("   Agregar proveedor");
    private JLabel lblResumen = new JLabel(" ");
    private JTable tblDatos = new JTable();
    private JScrollPane jScrollPane1 = new JScrollPane();

    public IFrmProveedores() {
        this.armarPantalla();
        this.LlenarLista();
    }

    private void armarPantalla(){

        this.setPreferredSize(new java.awt.Dimension(1163, 687));

        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(ClsEstilo.AZUL);
        lblTitulo.setIcon(new ImageIcon(getClass().getResource("/imagenes/titulo_proveedor.png")));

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
            b.setPreferredSize(new java.awt.Dimension(b == btnAgregar ? 190 : 125, 40));
        }
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        bntActualizar.addActionListener(this::bntActualizarActionPerformed);
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        tblDatos.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Cedula", "Contacto", "Apellidos", "Empresa", "Tipo", "Telefono", "Correo", "Direccion", "Estado" }
        ) {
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
        ClsEstilo.ocultarColumna(tblDatos, 0);
        tblDatos.getColumnModel().getColumn(1).setPreferredWidth(110);
        tblDatos.getColumnModel().getColumn(3).setPreferredWidth(140);
        tblDatos.getColumnModel().getColumn(5).setPreferredWidth(100);
        tblDatos.getColumnModel().getColumn(6).setPreferredWidth(100);
        tblDatos.getColumnModel().getColumn(4).setPreferredWidth(170);
        tblDatos.getColumnModel().getColumn(7).setPreferredWidth(170);
        tblDatos.getColumnModel().getColumn(8).setPreferredWidth(170);
        tblDatos.getColumnModel().getColumn(9).setPreferredWidth(90);

        tblDatos.getColumnModel().getColumn(9).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada, boolean foco, int fila, int columna) {
                Component c = super.getTableCellRendererComponent(tabla, valor, seleccionada, foco, fila, columna);
                boolean inactivo = valor.toString().equals("Inactivo");
                c.setForeground(inactivo ? new Color(200, 40, 40) : ClsEstilo.AZUL);
                c.setFont(c.getFont().deriveFont(inactivo ? Font.BOLD : Font.PLAIN));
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

        int activos = 0;
        int inactivos = 0;

        for(Proveedor entidad : lista) {

            boolean encontrado = true;

            if (!buscar.isEmpty()) {
                buscar = buscar.toLowerCase();
                if (
                        !String.valueOf(entidad.getId()).contains(buscar) &&
                        !entidad.getCedula().toLowerCase().contains(buscar) &&
                        !entidad.getNombre().toLowerCase().contains(buscar) &&
                        !entidad.getApellidos().toLowerCase().contains(buscar) &&
                        !entidad.getEmpresa().toLowerCase().contains(buscar) &&
                        !entidad.getTipoProveedor().toLowerCase().contains(buscar) &&
                        !entidad.getTelefono().toLowerCase().contains(buscar) &&
                        !entidad.getCorreo().toLowerCase().contains(buscar) &&
                        !entidad.getDireccion().toLowerCase().contains(buscar)
                   ) {
                    encontrado = false;
                }
            }

            if (encontrado) {
                Object[] fila = new Object[]{
                    entidad.getId(),
                    entidad.getCedula(),
                    entidad.getNombre(),
                    entidad.getApellidos(),
                    entidad.getEmpresa(),
                    entidad.getTipoProveedor(),
                    entidad.getTelefono(),
                    entidad.getCorreo(),
                    entidad.getDireccion(),
                    entidad.isActivo() ? "Activo" : "Inactivo"
                };
                modelo.addRow(fila);

                if (entidad.isActivo()) {
                    activos++;
                }else{
                    inactivos++;
                }
            }
        }

        this.lblResumen.setText("Proveedores: " + (activos + inactivos)
                + "     Activos: " + activos
                + "     Inactivos: " + inactivos);
    }

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {
        this.LlenarLista(false, this.txtBuscar.getText());
    }

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {
        FrmAdministrarProveedor fAproveedor = new FrmAdministrarProveedor(0);
        fAproveedor.setVisible(true);
    }

    private void tblDatosMouseClicked(java.awt.event.MouseEvent evt) {
        int fila = this.tblDatos.rowAtPoint(evt.getPoint());

        if (fila >= 0) {
            this.id = Integer.parseInt(this.tblDatos.getValueAt(fila, 0).toString());
        }
    }

    private void bntActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.id > 0) {
            FrmAdministrarProveedor fAproveedor = new FrmAdministrarProveedor(this.id);
            fAproveedor.setVisible(true);
        }else{
            JOptionPane.showMessageDialog(
                    null,
                    "Por favor seleccione algun proveedor!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.id > 0) {

            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    "¿Esta seguro que desea eliminar el proveedor con el id: " + this.id + "?",
                    "Confirmar!",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcion == JOptionPane.YES_OPTION) {
                boolean eliminado = cruds.eliminar(id);

                if (eliminado) {
                    JOptionPane.showMessageDialog(
                        null,
                        "El proveedor se elimino correctamente!",
                        "Exito!",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    this.LlenarLista();
                }
            }

        }else{
            JOptionPane.showMessageDialog(
                    null,
                    "Por favor seleccione algun proveedor!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

}
