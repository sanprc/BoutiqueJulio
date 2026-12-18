package formularios;

import clases.ClsGlobales;

/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class MDIPrincipal extends javax.swing.JFrame {

    public MDIPrincipal() {
        initComponents();

        javax.swing.JMenuItem mnuUsuariosSistema = new javax.swing.JMenuItem("Usuarios del sistema");
        mnuUsuariosSistema.addActionListener(this::mnuUsuariosActionPerformed);
        mnuProcesos.insert(mnuUsuariosSistema, 0);

        mnuAcerca.addActionListener(this::mnuAcercaActionPerformed);

        this.lblCorreo.setText(ClsGlobales.usuarioGlobal.getCorreo());
        this.mnuUsuariosActionPerformed(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        desktopPane = new javax.swing.JDesktopPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnProductos = new javax.swing.JButton();
        btnProveedores = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        menuBar = new javax.swing.JMenuBar();
        mnuProcesos = new javax.swing.JMenu();
        mnuProductos = new javax.swing.JMenuItem();
        mnuProveedores = new javax.swing.JMenuItem();
        mnuInformacion = new javax.swing.JMenu();
        mnuAcerca = new javax.swing.JMenuItem();
        mnuSistema = new javax.swing.JMenu();
        mnuUsuarios = new javax.swing.JMenuItem();
        mnuCerrar = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Boutique Julio - Sistema de gestion");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(28, 56, 112));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/avatar-128x128-456320.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Bienvenido");

        lblCorreo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCorreo.setText("--");

        btnProductos.setBackground(new java.awt.Color(28, 56, 112));
        btnProductos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnProductos.setForeground(new java.awt.Color(255, 255, 255));
        btnProductos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icon_producto.png"))); // NOI18N
        btnProductos.setText("   Mantenimiento de productos");
        btnProductos.setBorderPainted(false);
        btnProductos.setContentAreaFilled(false);
        btnProductos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnProductos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProductos.addActionListener(this::btnProductosActionPerformed);

        btnProveedores.setBackground(new java.awt.Color(28, 56, 112));
        btnProveedores.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnProveedores.setForeground(new java.awt.Color(255, 255, 255));
        btnProveedores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icon_proveedor.png"))); // NOI18N
        btnProveedores.setText("   Mantenimiento de proveedores");
        btnProveedores.setBorderPainted(false);
        btnProveedores.setContentAreaFilled(false);
        btnProveedores.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnProveedores.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProveedores.addActionListener(this::btnProveedoresActionPerformed);

        btnUsuarios.setBackground(new java.awt.Color(28, 56, 112));
        btnUsuarios.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        btnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Text.png"))); // NOI18N
        btnUsuarios.setText("   Listado de usuarios");
        btnUsuarios.setBorderPainted(false);
        btnUsuarios.setContentAreaFilled(false);
        btnUsuarios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnUsuarios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);

        btnCerrar.setBackground(new java.awt.Color(28, 56, 112));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Abort.png"))); // NOI18N
        btnCerrar.setText("   Cerrar sesion");
        btnCerrar.setBorderPainted(false);
        btnCerrar.setContentAreaFilled(false);
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCerrar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(81, 81, 81))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblCorreo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnUsuarios, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnProveedores, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 284, Short.MAX_VALUE)
                            .addComponent(btnProductos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnCerrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jSeparator2))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCorreo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProveedores, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btnUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mnuProcesos.setMnemonic('f');
        mnuProcesos.setText("Mantenimientos");

        mnuProductos.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.SHIFT_DOWN_MASK));
        mnuProductos.setMnemonic('o');
        mnuProductos.setText("Mantenimiento de productos");
        mnuProductos.addActionListener(this::mnuProductosActionPerformed);
        mnuProcesos.add(mnuProductos);

        mnuProveedores.setMnemonic('s');
        mnuProveedores.setText("Mantenimiento de proveedores");
        mnuProveedores.addActionListener(this::mnuProveedoresActionPerformed);
        mnuProcesos.add(mnuProveedores);

        menuBar.add(mnuProcesos);

        mnuInformacion.setMnemonic('e');
        mnuInformacion.setText("Ayuda");

        mnuAcerca.setMnemonic('t');
        mnuAcerca.setText("Acerca de...");
        mnuInformacion.add(mnuAcerca);

        menuBar.add(mnuInformacion);

        mnuSistema.setMnemonic('h');
        mnuSistema.setText("Sesión");

        mnuUsuarios.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_U, java.awt.event.InputEvent.SHIFT_DOWN_MASK));
        mnuUsuarios.setMnemonic('c');
        mnuUsuarios.setText("Usuarios");
        mnuUsuarios.addActionListener(this::mnuUsuariosActionPerformed);
        mnuSistema.add(mnuUsuarios);

        mnuCerrar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.SHIFT_DOWN_MASK));
        mnuCerrar.setMnemonic('a');
        mnuCerrar.setText("Cerrar sesión");
        mnuCerrar.addActionListener(this::mnuCerrarActionPerformed);
        mnuSistema.add(mnuCerrar);

        menuBar.add(mnuSistema);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(desktopPane, javax.swing.GroupLayout.DEFAULT_SIZE, 929, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane, javax.swing.GroupLayout.DEFAULT_SIZE, 719, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        FrmLogin flogin = new FrmLogin();
        flogin.show();
    }//GEN-LAST:event_formWindowClosed

    private void mnuAcercaActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.ImageIcon logo = new javax.swing.ImageIcon(
                new javax.swing.ImageIcon(getClass().getResource("/imagenes/LogoJulio.png")).getImage().getScaledInstance(110, 110, java.awt.Image.SCALE_SMOOTH));
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Boutique Julio - Sistema de gestion\n"
                + "Mantenimientos de productos y proveedores\n\n"
                + "Desarrollado por: Sandra Milagros Vásquez Piscoya\n"
                + "Curso: Programación Cliente Servidor\n"
                + "Profesor: Juan Diego Pacheco Jiménez\n"
                + "Versión 1.0",
                "Acerca de...",
                javax.swing.JOptionPane.INFORMATION_MESSAGE,
                logo
        );
    }

    private void mnuCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_mnuCerrarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        this.mnuCerrarActionPerformed(null);
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void mnuUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuUsuariosActionPerformed

        ClsGlobales.fUsuarios = new IFrmUsuarios();

        this.desktopPane.removeAll();
        this.desktopPane.add(ClsGlobales.fUsuarios);
        ClsGlobales.fUsuarios.setVisible(true);

        try{
            ClsGlobales.fUsuarios.setMaximum(true);
        }catch(Exception e){}
    }//GEN-LAST:event_mnuUsuariosActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        this.mnuUsuariosActionPerformed(null);
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void mnuProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProductosActionPerformed

        ClsGlobales.fProductos = new IFrmProductos();

        this.desktopPane.removeAll();
        this.desktopPane.add(ClsGlobales.fProductos);
        ClsGlobales.fProductos.setVisible(true);

        try{
            ClsGlobales.fProductos.setMaximum(true);
        }catch(Exception e){}
    }//GEN-LAST:event_mnuProductosActionPerformed

    private void btnProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProductosActionPerformed
        this.mnuProductosActionPerformed(null);
    }//GEN-LAST:event_btnProductosActionPerformed

    private void mnuProveedoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProveedoresActionPerformed

        ClsGlobales.fProveedores = new IFrmProveedores();

        this.desktopPane.removeAll();
        this.desktopPane.add(ClsGlobales.fProveedores);
        ClsGlobales.fProveedores.setVisible(true);

        try{
            ClsGlobales.fProveedores.setMaximum(true);
        }catch(Exception e){}
    }//GEN-LAST:event_mnuProveedoresActionPerformed

    private void btnProveedoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedoresActionPerformed
        this.mnuProveedoresActionPerformed(null);
    }//GEN-LAST:event_btnProveedoresActionPerformed

    public static void main(String args[]) {

        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MDIPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MDIPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MDIPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MDIPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MDIPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnProductos;
    private javax.swing.JButton btnProveedores;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JDesktopPane desktopPane;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem mnuAcerca;
    private javax.swing.JMenuItem mnuCerrar;
    private javax.swing.JMenuItem mnuProductos;
    private javax.swing.JMenuItem mnuProveedores;
    private javax.swing.JMenu mnuInformacion;
    private javax.swing.JMenu mnuProcesos;
    private javax.swing.JMenu mnuSistema;
    private javax.swing.JMenuItem mnuUsuarios;
    // End of variables declaration//GEN-END:variables

}
