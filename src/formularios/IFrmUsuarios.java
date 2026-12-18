package formularios;

import clases.ClsEstilo;
import dao.UsuarioDAO;
import dominio.Usuario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import puertos.Iautenticacion;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class IFrmUsuarios extends javax.swing.JInternalFrame {

    ArrayList<Usuario> lista = new ArrayList<Usuario>();
    Iautenticacion auth = new UsuarioDAO();

    private JLabel lblTitulo = new JLabel("Lista de usuarios del sistema");
    private JLabel lblBuscar = new JLabel("Buscar");
    private JTextField txtBuscar = new JTextField();
    private JLabel lblResumen = new JLabel(" ");
    private JTable tblDatos = new JTable();
    private JScrollPane jScrollPane1 = new JScrollPane();

    public IFrmUsuarios() {
        this.armarPantalla();
        this.LlenarLista();
    }

    private void armarPantalla(){

        this.setPreferredSize(new java.awt.Dimension(1163, 687));

        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(ClsEstilo.AZUL);

        lblBuscar.setForeground(ClsEstilo.AZUL);
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtBuscar.setBorder(BorderFactory.createLineBorder(ClsEstilo.ACENTO, 2));
        txtBuscar.setPreferredSize(new java.awt.Dimension(220, 36));
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        tblDatos.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Nombre completo", "Telefono", "Correo electronico", "Estado" }
        ) {
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jScrollPane1.setViewportView(tblDatos);
        ClsEstilo.estilizarTabla(tblDatos, jScrollPane1);
        ClsEstilo.ocultarColumna(tblDatos, 0);
        tblDatos.getColumnModel().getColumn(1).setPreferredWidth(220);
        tblDatos.getColumnModel().getColumn(2).setPreferredWidth(100);
        tblDatos.getColumnModel().getColumn(3).setPreferredWidth(280);
        tblDatos.getColumnModel().getColumn(4).setPreferredWidth(90);

        tblDatos.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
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

        JPanel panelNorte = new JPanel(new BorderLayout(0, 14));
        panelNorte.setOpaque(false);
        panelNorte.add(lblTitulo, BorderLayout.NORTH);
        panelBuscar.setPreferredSize(new java.awt.Dimension(220, 62));
        JPanel alinear = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        alinear.setOpaque(false);
        alinear.add(panelBuscar);
        panelNorte.add(alinear, BorderLayout.CENTER);

        JPanel contenido = new JPanel(new BorderLayout(0, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(26, 16, 14, 14));
        contenido.add(panelNorte, BorderLayout.NORTH);
        contenido.add(jScrollPane1, BorderLayout.CENTER);
        contenido.add(lblResumen, BorderLayout.SOUTH);

        ClsEstilo.fondoConLogo(this, contenido);

        pack();
    }

    public void LlenarLista(){
        this.LlenarLista(true, "");
    }

    public void LlenarLista(boolean recargar, String buscar){

        DefaultTableModel modelo = (DefaultTableModel) this.tblDatos.getModel();
        modelo.setRowCount(0);

        if (lista.size() == 0 || recargar){
            lista = auth.Listar();
        }

        int total = 0;

        for(Usuario entidad : lista) {

            boolean encontrado = true;

            if (!buscar.isEmpty()) {
                buscar = buscar.toLowerCase();
                if (
                        !String.valueOf(entidad.getId()).contains(buscar) &&
                        !String.valueOf(entidad.getNombreCompleto()).toLowerCase().contains(buscar) &&
                        !String.valueOf(entidad.getTelefono()).toLowerCase().contains(buscar) &&
                        !entidad.getCorreo().toLowerCase().contains(buscar)
                   ) {
                    encontrado = false;
                }
            }

            if (encontrado) {
                Object[] fila = new Object[]{
                    entidad.getId(),
                    entidad.getNombreCompleto(),
                    entidad.getTelefono(),
                    entidad.getCorreo(),
                    entidad.isActivo() ? "Activo" : "Inactivo"
                };
                modelo.addRow(fila);
                total++;
            }
        }

        this.lblResumen.setText("Usuarios registrados: " + total);
    }

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {
        this.LlenarLista(false, this.txtBuscar.getText());
    }

}
