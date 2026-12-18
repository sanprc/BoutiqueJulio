package formularios;

import dao.UsuarioDAO;
import puertos.Iautenticacion;
import javax.swing.JOptionPane;

/**
 *
 * @author sandramilagrosvasquezpiscoya
 */
public class FrmRecuperarClave extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmRecuperarClave.class.getName());
    private Iautenticacion dao = new UsuarioDAO();

    public FrmRecuperarClave() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        lblPregunta = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtRespuesta = new javax.swing.JTextField();
        btnValidar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Recuperar contraseña - Boutique Julio");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(218, 232, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.setPreferredSize(new java.awt.Dimension(440, 490));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(28, 56, 112));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel1.setText("Recuperar contraseña");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(28, 56, 112));
        jLabel2.setText("Correo electrónico");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));

        jPanel1.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 115, 360, -1));

        btnBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnBuscar.setBackground(new java.awt.Color(96, 136, 206));
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBuscar.setText("Buscar pregunta de seguridad");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 360, 40));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(28, 56, 112));
        jLabel3.setText("Pregunta de seguridad:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, -1, -1));

        lblPregunta.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        lblPregunta.setForeground(new java.awt.Color(28, 56, 112));
        lblPregunta.setText("-");
        jPanel1.add(lblPregunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 245, 360, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(28, 56, 112));
        jLabel4.setText("Respuesta de seguridad");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, -1, -1));

        txtRespuesta.setEnabled(false);
        jPanel1.add(txtRespuesta, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 315, 360, -1));

        btnValidar.setEnabled(false);
        btnValidar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnValidar.setBackground(new java.awt.Color(28, 56, 112));
        btnValidar.setForeground(new java.awt.Color(255, 255, 255));
        btnValidar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnValidar.setText("Validar y restablecer contraseña");
        btnValidar.addActionListener(this::btnValidarActionPerformed);
        jPanel1.add(btnValidar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 365, 360, 40));

        btnRegresar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnRegresar.setBackground(new java.awt.Color(96, 136, 206));
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        jPanel1.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 420, 360, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        FrmLogin fLogin = new FrmLogin();
        fLogin.setVisible(true);
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {

        String correo = this.txtCorreo.getText().trim();

        if (correo.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el correo electrónico",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String pregunta = dao.ObtenerPregunta(correo);

        if (pregunta != null) {
            this.lblPregunta.setText(pregunta);
            this.txtRespuesta.setEnabled(true);
            this.btnValidar.setEnabled(true);
        } else {
            this.lblPregunta.setText("-");
            this.txtRespuesta.setEnabled(false);
            this.btnValidar.setEnabled(false);
        }

    }
    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed

        String correo = this.txtCorreo.getText().trim();
        String respuesta = this.txtRespuesta.getText().trim();

        if (respuesta.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese la respuesta de seguridad",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (dao.RecuperarClave(correo, respuesta)) {
            this.dispose();
        }

    }

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        this.dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FrmRecuperarClave().setVisible(true));
    }

    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnValidar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblPregunta;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtRespuesta;
}
