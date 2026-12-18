package formularios;

import clases.ClsEstilo;
import clases.ClsGlobales;
import clases.ClsImagen;
import dao.ProductoDAO;
import dao.ProveedorDAO;
import dominio.Producto;
import dominio.Proveedor;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import puertos.IProducto;
import puertos.IProveedor;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class FrmAdministrarProducto extends javax.swing.JFrame {

    private int id = 0;
    private IProducto crud = new ProductoDAO();
    private IProveedor crudProveedor = new ProveedorDAO();

    private String rutaActual = "";
    private File fotoElegida = null;

    private JPanel jPanel1 = new JPanel();
    private JTextField txtCodigo = new JTextField();
    private JTextField txtPrecio = new JTextField();
    private JTextField txtNombre = new JTextField();
    private JTextField txtMarca = new JTextField();
    private JComboBox<String> cmbCategoria = new JComboBox<>();
    private JComboBox<String> cmbTalla = new JComboBox<>();
    private JTextField txtColor = new JTextField();
    private JTextField txtStock = new JTextField();
    private JComboBox<Proveedor> cmbProveedor = new JComboBox<>();
    private JTextArea txtDescripcion = new JTextArea();
    private JLabel lblFoto = new JLabel("Sin foto", SwingConstants.CENTER);
    private JButton btnFoto = new JButton("Elegir foto");
    private JButton btnQuitarFoto = new JButton("Quitar foto");
    private JButton btnGuardar = new JButton("Guardar datos");
    private JButton btnCerrar = new JButton("Cerrar");

    public FrmAdministrarProducto(int ids) {
        this.armarPantalla();
        ClsGlobales.fprincipal.setEnabled(false);

        this.id = ids;
        this.cargarProveedores();

        if (this.id > 0) {

            Producto p = crud.buscarPorId(this.id);

            if (p == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "No se pudo cargar la informacion del producto!",
                        "Error!",
                        JOptionPane.ERROR_MESSAGE
                );
                this.dispose();
                ClsGlobales.fProductos.LlenarLista();
                return;
            }

            this.txtCodigo.setText(p.getCodigo());
            this.txtNombre.setText(p.getNombre());
            this.txtMarca.setText(p.getMarca());
            this.cmbCategoria.setSelectedItem(p.getCategoria());
            this.cmbTalla.setSelectedItem(p.getTalla());
            this.txtColor.setText(p.getColor());
            this.txtPrecio.setText(String.valueOf(p.getPrecio()));
            this.txtStock.setText(String.valueOf(p.getStock()));
            this.txtDescripcion.setText(p.getDescripcion());

            for (int i = 0; i < cmbProveedor.getItemCount(); i++) {
                if (cmbProveedor.getItemAt(i).getId() == p.getIdProveedor()) {
                    cmbProveedor.setSelectedIndex(i);
                }
            }

            this.rutaActual = p.getImagen() == null ? "" : p.getImagen();
            this.mostrarFoto(this.rutaActual);
        }
    }

    private void cargarProveedores(){
        DefaultComboBoxModel<Proveedor> modelo = new DefaultComboBoxModel<>();
        modelo.addElement(new Proveedor(0, "Sin proveedor", "", "", "", "", true, "", "", ""));

        ArrayList<Proveedor> proveedores = crudProveedor.listar();

        for (Proveedor pr : proveedores) {
            modelo.addElement(pr);
        }

        cmbProveedor.setModel(modelo);
    }

    private void mostrarFoto(String ruta){
        ImageIcon icono = ClsImagen.cargar(ruta, 220, 220);

        if (icono == null) {
            lblFoto.setIcon(null);
            lblFoto.setText("Sin foto");
        }else{
            lblFoto.setText("");
            lblFoto.setIcon(icono);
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
        setTitle("ADMINISTRAR PRODUCTOS");
        setAlwaysOnTop(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel1.setBackground(ClsEstilo.FONDO);
        jPanel1.setLayout(null);
        jPanel1.setPreferredSize(new java.awt.Dimension(760, 690));

        JLabel logo = new JLabel(new ImageIcon(new ImageIcon(getClass().getResource("/imagenes/LogoJulio.png")).getImage().getScaledInstance(170, 170, java.awt.Image.SCALE_SMOOTH)));
        logo.setBounds(545, 0, 170, 170);
        jPanel1.add(logo);

        JLabel titulo = new JLabel("Administracion de productos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(ClsEstilo.AZUL);
        titulo.setIcon(new ImageIcon(getClass().getResource("/imagenes/titulo_producto.png")));
        titulo.setBounds(30, 35, 400, 45);
        jPanel1.add(titulo);

        etiqueta("Codigo", 30, 100);
        campo(txtCodigo, 30, 122, 210, 38);
        etiqueta("Precio", 260, 100);
        campo(txtPrecio, 260, 122, 210, 38);

        etiqueta("Nombre del producto", 30, 175);
        campo(txtNombre, 30, 197, 210, 38);
        etiqueta("Marca", 260, 175);
        campo(txtMarca, 260, 197, 210, 38);

        etiqueta("Categoria", 30, 250);
        cmbCategoria.setModel(new DefaultComboBoxModel<>(new String[] { "Blusas", "Pantalones", "Vestidos", "Faldas", "Zapatos", "Accesorios", "Otros" }));
        cmbCategoria.setSelectedIndex(-1);
        campo(cmbCategoria, 30, 272, 210, 38);
        etiqueta("Talla", 260, 250);
        cmbTalla.setModel(new DefaultComboBoxModel<>(new String[] { "XS", "S", "M", "L", "XL", "Unica", "35", "36", "37", "38", "39", "40" }));
        cmbTalla.setSelectedIndex(-1);
        campo(cmbTalla, 260, 272, 210, 38);

        etiqueta("Color", 30, 325);
        campo(txtColor, 30, 347, 210, 38);
        etiqueta("Stock (unidades)", 260, 325);
        campo(txtStock, 260, 347, 210, 38);

        etiqueta("Proveedor", 30, 400);
        campo(cmbProveedor, 30, 422, 440, 38);

        etiqueta("Descripcion", 30, 475);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        campo(scrollDescripcion, 30, 497, 440, 70);

        etiqueta("Foto del producto", 500, 180);
        lblFoto.setBorder(BorderFactory.createLineBorder(ClsEstilo.ACENTO, 2));
        lblFoto.setOpaque(true);
        lblFoto.setBackground(Color.WHITE);
        lblFoto.setForeground(ClsEstilo.ACENTO);
        campo(lblFoto, 500, 205, 230, 230);

        ClsEstilo.estilizarBoton(btnFoto, ClsEstilo.ACENTO);
        btnFoto.addActionListener(this::btnFotoActionPerformed);
        campo(btnFoto, 500, 445, 230, 38);

        ClsEstilo.estilizarBoton(btnQuitarFoto, ClsEstilo.ACENTO);
        btnQuitarFoto.addActionListener(this::btnQuitarFotoActionPerformed);
        campo(btnQuitarFoto, 500, 490, 230, 38);

        campo(new JSeparator(), 20, 595, 710, 10);

        ClsEstilo.estilizarBoton(btnCerrar, ClsEstilo.ACENTO);
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);
        campo(btnCerrar, 30, 620, 210, 50);

        ClsEstilo.estilizarBoton(btnGuardar, ClsEstilo.AZUL);
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        campo(btnGuardar, 260, 620, 210, 50);

        getContentPane().add(jPanel1);
        pack();
        setLocationRelativeTo(null);
    }

    private void btnFotoActionPerformed(java.awt.event.ActionEvent evt) {

        this.setAlwaysOnTop(false);

        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la foto del producto");
        selector.setFileFilter(new FileNameExtensionFilter("Imagenes (png, jpg, jpeg)", "png", "jpg", "jpeg"));

        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            this.fotoElegida = selector.getSelectedFile();
            this.mostrarFoto(this.fotoElegida.getAbsolutePath());
        }

        this.setAlwaysOnTop(true);
    }

    private void btnQuitarFotoActionPerformed(java.awt.event.ActionEvent evt) {
        this.fotoElegida = null;
        this.rutaActual = "";
        this.mostrarFoto("");
    }

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {

        this.setAlwaysOnTop(false);
        double precio;
        int stock;

        try{
            precio = Double.parseDouble(this.txtPrecio.getText().trim().replace(",", "."));
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "El precio debe ser un numero valido!", "Error!", JOptionPane.ERROR_MESSAGE);
            this.setAlwaysOnTop(true);
            return;
        }

        try{
            stock = Integer.parseInt(this.txtStock.getText().trim());
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "El stock debe ser un numero entero!", "Error!", JOptionPane.ERROR_MESSAGE);
            this.setAlwaysOnTop(true);
            return;
        }

        String ruta = this.rutaActual;

        if (this.fotoElegida != null) {
            try{
                ruta = ClsImagen.copiarFoto(this.fotoElegida);
            }catch(IOException e){
                JOptionPane.showMessageDialog(null, "No se pudo guardar la foto: " + e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE);
                this.setAlwaysOnTop(true);
                return;
            }
        }

        Proveedor proveedor = (Proveedor) this.cmbProveedor.getSelectedItem();

        Producto entidad = new Producto(
                id,
                this.txtCodigo.getText(),
                this.txtNombre.getText(),
                this.txtMarca.getText(),
                (String) this.cmbCategoria.getSelectedItem(),
                (String) this.cmbTalla.getSelectedItem(),
                this.txtColor.getText(),
                this.txtDescripcion.getText(),
                precio,
                stock,
                proveedor == null ? 0 : proveedor.getId(),
                "",
                ruta
        );

        boolean procesado = false;

        if (id > 0) {
            procesado = crud.actualizar(entidad);
        }else{
            procesado = crud.crear(entidad);
        }

        if (procesado) {
            this.dispose();
            ClsGlobales.fProductos.LlenarLista();
        }else{
            this.setAlwaysOnTop(true);
        }
    }

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        ClsGlobales.fprincipal.setEnabled(true);
        ClsGlobales.fprincipal.setVisible(true);
    }

}
