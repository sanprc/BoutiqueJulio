package formularios;

import clases.ClsEstilo;
import clases.ClsGlobales;
import dao.ProveedorDAO;
import dominio.Proveedor;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import puertos.IProveedor;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class FrmAdministrarProveedor extends javax.swing.JFrame {

    private int id = 0;
    private IProveedor crud = new ProveedorDAO();

    private JPanel jPanel1 = new JPanel();
    private JFormattedTextField txtCedula = new JFormattedTextField();
    private JFormattedTextField txtTelefono = new JFormattedTextField();
    private JTextField txtNombre = new JTextField();
    private JTextField txtApellidos = new JTextField();
    private JTextField txtEmpresa = new JTextField();
    private JComboBox<String> cmbTipoProveedor = new JComboBox<>();
    private JTextField txtCorreo = new JTextField();
    private JTextField txtDireccion = new JTextField();
    private JCheckBox chkActivo = new JCheckBox("Proveedor activo", true);
    private JButton btnGuardar = new JButton("Guardar datos");
    private JButton btnCerrar = new JButton("Cerrar");

    public FrmAdministrarProveedor(int ids) {
        this.armarPantalla();
        ClsGlobales.fprincipal.setEnabled(false);

        this.id = ids;

        if (this.id > 0) {

            Proveedor c = crud.buscarPorId(this.id);

            if (c == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "No se pudo cargar la informacion del proveedor!",
                        "Error!",
                        JOptionPane.ERROR_MESSAGE
                );
                this.dispose();
                ClsGlobales.fProveedores.LlenarLista();
                return;
            }

            this.txtCedula.setText(c.getCedula());
            this.txtNombre.setText(c.getNombre());
            this.txtApellidos.setText(c.getApellidos());
            this.txtEmpresa.setText(c.getEmpresa());
            this.cmbTipoProveedor.setSelectedItem(c.getTipoProveedor());
            this.txtTelefono.setText(c.getTelefono());
            this.txtCorreo.setText(c.getCorreo());
            this.txtDireccion.setText(c.getDireccion());
            this.chkActivo.setSelected(c.isActivo());
        }
    }

    private JLabel etiqueta(String texto, int x, int y){
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(ClsEstilo.AZUL);
        l.setBounds(x, y, 220, 20);
        jPanel1.add(l);
        return l;
    }

    private void campo(javax.swing.JComponent c, int x, int y, int ancho, int alto){
        c.setBounds(x, y, ancho, alto);
        jPanel1.add(c);
    }

    private void armarPantalla(){

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ADMINISTRAR PROVEEDORES");
        setAlwaysOnTop(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel1.setBackground(ClsEstilo.FONDO);
        jPanel1.setLayout(null);
        jPanel1.setPreferredSize(new java.awt.Dimension(500, 690));

        JLabel logo = new JLabel(new ImageIcon(new ImageIcon(getClass().getResource("/imagenes/LogoJulio.png")).getImage().getScaledInstance(110, 110, java.awt.Image.SCALE_SMOOTH)));
        logo.setBounds(375, 0, 110, 110);
        jPanel1.add(logo);

        JLabel titulo = new JLabel("Administracion de proveedores");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(ClsEstilo.AZUL);
        titulo.setIcon(new ImageIcon(getClass().getResource("/imagenes/titulo_proveedor.png")));
        titulo.setBounds(30, 35, 350, 45);
        jPanel1.add(titulo);

        try {
            txtCedula.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("#-####-####")));
            txtTelefono.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("####-####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        etiqueta("Cedula del contacto", 30, 100);
        campo(txtCedula, 30, 122, 210, 38);
        etiqueta("Telefono", 260, 100);
        campo(txtTelefono, 260, 122, 210, 38);

        etiqueta("Nombre del contacto", 30, 175);
        campo(txtNombre, 30, 197, 210, 38);
        etiqueta("Apellidos del contacto", 260, 175);
        campo(txtApellidos, 260, 197, 210, 38);

        etiqueta("Empresa", 30, 250);
        campo(txtEmpresa, 30, 272, 210, 38);
        etiqueta("Tipo de proveedor", 260, 250);
        cmbTipoProveedor.setModel(new DefaultComboBoxModel<>(new String[] { "Ropa", "Calzado", "Accesorios", "Telas", "Otros" }));
        cmbTipoProveedor.setSelectedIndex(-1);
        campo(cmbTipoProveedor, 260, 272, 210, 38);

        etiqueta("Correo electronico", 30, 325);
        campo(txtCorreo, 30, 347, 440, 38);

        etiqueta("Direccion", 30, 400);
        campo(txtDireccion, 30, 422, 440, 38);

        chkActivo.setOpaque(false);
        chkActivo.setForeground(ClsEstilo.AZUL);
        chkActivo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo(chkActivo, 30, 480, 300, 30);

        campo(new JSeparator(), 20, 545, 460, 10);

        ClsEstilo.estilizarBoton(btnCerrar, ClsEstilo.ACENTO);
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);
        campo(btnCerrar, 30, 575, 210, 50);

        ClsEstilo.estilizarBoton(btnGuardar, ClsEstilo.AZUL);
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        campo(btnGuardar, 260, 575, 210, 50);

        getContentPane().add(jPanel1);
        pack();
        setLocationRelativeTo(null);
    }

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {

        this.setAlwaysOnTop(false);

        Proveedor entidad = new Proveedor(
                id,
                this.txtEmpresa.getText(),
                (String) this.cmbTipoProveedor.getSelectedItem(),
                this.txtTelefono.getText(),
                this.txtCorreo.getText(),
                this.txtDireccion.getText(),
                this.chkActivo.isSelected(),
                this.txtCedula.getText(),
                this.txtNombre.getText(),
                this.txtApellidos.getText()
        );

        boolean procesado = false;

        if (id > 0) {
            procesado = crud.actualizar(entidad);
        }else{
            procesado = crud.crear(entidad);
        }

        if (procesado) {
            this.dispose();
            ClsGlobales.fProveedores.LlenarLista();
        }else{
            this.setAlwaysOnTop(true);
        }
    }

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        ClsGlobales.fprincipal.setEnabled(true);
        ClsGlobales.fprincipal.setVisible(true);
    }

}
