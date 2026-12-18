package formularios;

import clases.ClsEstilo;
import dao.UsuarioDAO;
import dominio.Usuario;
import java.awt.Color;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import puertos.Iautenticacion;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class FrmRegistro extends javax.swing.JFrame {

    private JPanel jPanel1 = new JPanel();
    private JTextField txtNombre = new JTextField();
    private JFormattedTextField txtTelefono = new JFormattedTextField();
    private JTextField txtCorreo = new JTextField();
    private JPasswordField txtClave = new JPasswordField();
    private JPasswordField txtConfirmar = new JPasswordField();
    private JComboBox<String> cmbPregunta = new JComboBox<>();
    private JTextField txtRespuesta = new JTextField();
    private JButton btnRegistrar = new JButton("Registrar usuario");
    private JButton btnLimpiar = new JButton("Limpiar");
    private JButton btnVolver = new JButton("Volver al login");

    public FrmRegistro() {
        this.armarPantalla();
    }

    private void etiqueta(String texto, int x, int y){
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(ClsEstilo.AZUL);
        l.setBounds(x, y, 340, 20);
        jPanel1.add(l);
    }

    private void campo(JComponent c, int x, int y){
        c.setBounds(x, y, 340, 38);
        jPanel1.add(c);
    }

    private void armarPantalla(){

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("REGISTRO DE USUARIOS");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel1.setBackground(ClsEstilo.FONDO);
        jPanel1.setLayout(null);
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 690));

        JLabel banner = new JLabel(new ImageIcon(getClass().getResource("/imagenes/fondo banner.png")));
        banner.setBounds(0, 0, 436, 220);
        jPanel1.add(banner);

        JLabel titulo = new JLabel("Registro de usuarios");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(ClsEstilo.AZUL);
        titulo.setBounds(470, 80, 300, 34);
        jPanel1.add(titulo);

        JLabel subtitulo = new JLabel("<html>Complete todos los datos para crear su cuenta de Boutique Julio.</html>");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(ClsEstilo.AZUL);
        subtitulo.setBounds(470, 120, 290, 50);
        jPanel1.add(subtitulo);

        try {
            txtTelefono.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("####-####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        cmbPregunta.setModel(new DefaultComboBoxModel<>(new String[] {
            "¿Cuál es el nombre de su primera mascota?",
            "¿Cuál es su comida favorita?",
            "¿En qué ciudad nació?",
            "¿Cuál es el segundo nombre de su madre?" }));
        cmbPregunta.setSelectedIndex(-1);

        etiqueta("Nombre completo", 40, 240);
        campo(txtNombre, 40, 262);
        etiqueta("Correo electronico", 40, 322);
        campo(txtCorreo, 40, 344);
        etiqueta("Contraseña", 40, 404);
        campo(txtClave, 40, 426);
        etiqueta("Confirmar contraseña", 40, 486);
        campo(txtConfirmar, 40, 508);

        etiqueta("Telefono", 420, 240);
        campo(txtTelefono, 420, 262);
        etiqueta("Pregunta de seguridad", 420, 322);
        campo(cmbPregunta, 420, 344);
        etiqueta("Respuesta de seguridad", 420, 404);
        campo(txtRespuesta, 420, 426);

        JSeparator sep = new JSeparator();
        sep.setBounds(20, 575, 760, 10);
        jPanel1.add(sep);

        ClsEstilo.estilizarBoton(btnRegistrar, ClsEstilo.AZUL);
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);
        btnRegistrar.setBounds(40, 605, 340, 50);
        jPanel1.add(btnRegistrar);

        ClsEstilo.estilizarBoton(btnLimpiar, ClsEstilo.ACENTO);
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);
        btnLimpiar.setBounds(420, 605, 160, 50);
        jPanel1.add(btnLimpiar);

        ClsEstilo.estilizarBoton(btnVolver, ClsEstilo.ACENTO);
        btnVolver.addActionListener(this::btnVolverActionPerformed);
        btnVolver.setBounds(600, 605, 160, 50);
        jPanel1.add(btnVolver);

        getContentPane().add(jPanel1);
        pack();
        setLocationRelativeTo(null);
    }

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        FrmLogin flogin = new FrmLogin();
        flogin.show();
    }

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        this.txtNombre.setText("");
        this.txtTelefono.setValue(null);
        this.txtCorreo.setText("");
        this.txtClave.setText("");
        this.txtConfirmar.setText("");
        this.cmbPregunta.setSelectedIndex(-1);
        this.txtRespuesta.setText("");
    }

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {

        Usuario usuario = new Usuario(
                this.txtNombre.getText(),
                this.txtTelefono.getText(),
                this.txtCorreo.getText(),
                new String(this.txtClave.getPassword()),
                true,
                (String) this.cmbPregunta.getSelectedItem(),
                this.txtRespuesta.getText()
        );

        Iautenticacion auth = new UsuarioDAO();

        if(auth.Registrar(usuario, new String(this.txtConfirmar.getPassword()))){
            this.dispose();
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrmRegistro().setVisible(true));
    }
}
