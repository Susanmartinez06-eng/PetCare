/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formularios;

import javax.swing.JFrame;

/**
 *
 * @author Dell Optiplex 7050
 */
public class FrmPropietarios extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmPropietarios.class.getName());
    private final CRUD.PropietarioDAO propietarioDAO = new CRUD.PropietarioDAO();

    /**
     * Creates new form FrmPropietarios
     */
    public FrmPropietarios() {
        initComponents();
        aplicarEstilo();
        agregarScroll();
        cargarTablaPropietarios();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void aplicarEstilo() {

        java.awt.Color fondo = new java.awt.Color(239, 248, 250);
        java.awt.Color azul = new java.awt.Color(35, 116, 135);
        java.awt.Color verde = new java.awt.Color(73, 165, 145);
        java.awt.Color blanco = java.awt.Color.WHITE;

        // Ventana principal
        setTitle("PETCARE 360 - Gestión de propietarios");
        getContentPane().setBackground(fondo);

        // Título principal
        jLabel1.setText("PETCARE 360 - REGISTRO DE PROPIETARIOS");
        jLabel1.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 25));
        jLabel1.setForeground(azul);

        // Etiquetas
        java.awt.Font fuenteEtiquetas
                = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14);

        jLabel2.setFont(fuenteEtiquetas);
        jLabel3.setFont(fuenteEtiquetas);
        jLabel4.setFont(fuenteEtiquetas);
        jLabel5.setFont(fuenteEtiquetas);
        jLabel6.setFont(fuenteEtiquetas);

        jLabel2.setForeground(azul);
        jLabel3.setForeground(azul);
        jLabel4.setForeground(azul);
        jLabel5.setForeground(azul);
        jLabel6.setForeground(azul);

        jLabel4.setText("Correo electrónico:");

        // Campos de texto
        estilizarCampo(txtNombre);
        estilizarCampo(txtTelefono);
        estilizarCampo(txtCorreo);
        estilizarCampo(txtDireccion);
        estilizarCampo(txtIdPropietario);

        // Botones
        estilizarBoton(btnGuardar, verde);
        estilizarBoton(btnModificar, azul);
        estilizarBoton(btnEliminar,
                new java.awt.Color(190, 75, 75));
        estilizarBoton(btnBuscar,
                new java.awt.Color(45, 145, 160));
        estilizarBoton(btnLimpiar,
                new java.awt.Color(110, 125, 135));
        estilizarBoton(btnMenu, new java.awt.Color(27, 94, 59));

        // Tabla de propietarios
        tablaPropietarios.setRowHeight(32);
        tablaPropietarios.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));

        tablaPropietarios.setForeground(
                new java.awt.Color(55, 70, 75));

        tablaPropietarios.setBackground(blanco);

        tablaPropietarios.setSelectionBackground(
                new java.awt.Color(190, 230, 225));

        tablaPropietarios.setSelectionForeground(azul);

        tablaPropietarios.setGridColor(
                new java.awt.Color(220, 235, 238));

        tablaPropietarios.setShowGrid(true);
        tablaPropietarios.setFillsViewportHeight(true);

        // Encabezado de la tabla
        tablaPropietarios.getTableHeader().setFont(
                new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        tablaPropietarios.getTableHeader().setBackground(azul);
        tablaPropietarios.getTableHeader().setForeground(blanco);
        tablaPropietarios.getTableHeader().setReorderingAllowed(false);

        // Panel de desplazamiento
        jScrollPane2.getViewport().setBackground(blanco);

        jScrollPane2.setBorder(
                javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(210, 230, 235)));

    }

    private void estilizarCampo(javax.swing.JTextField campo) {

        campo.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 14));

        campo.setBackground(java.awt.Color.WHITE);

        campo.setForeground(
                new java.awt.Color(45, 65, 70));

        campo.setPreferredSize(new java.awt.Dimension(315, 34));

        campo.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                new java.awt.Color(190, 215, 220)),
                        javax.swing.BorderFactory.createEmptyBorder(
                                6, 9, 6, 9)
                )
        );
    }

    private void estilizarBoton(
            javax.swing.JButton boton,
            java.awt.Color color) {

        boton.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 12));

        boton.setBackground(color);
        boton.setForeground(java.awt.Color.WHITE);

        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);

        boton.setPreferredSize(new java.awt.Dimension(115, 38));

        boton.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR));
    }

    private void cargarTablaPropietarios() {

        javax.swing.table.DefaultTableModel modelo
                = (javax.swing.table.DefaultTableModel) tablaPropietarios.getModel();

        modelo.setRowCount(0);

        java.util.List<ModeloPadre.Propietario> lista
                = propietarioDAO.listar();

        for (ModeloPadre.Propietario propietario : lista) {

            modelo.addRow(new Object[]{
                propietario.getIdPropietario(),
                propietario.getNombre(),
                propietario.getTelefono(),
                propietario.getCorreo(),
                propietario.getDireccion()
            });
        }
    }

    private void agregarScroll() {

        // Envolver todo el contenido de la ventana en un scroll
        javax.swing.JScrollPane scroll
                = new javax.swing.JScrollPane(getContentPane());

        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);

        setContentPane(scroll);

        // Que la ventana nunca sea más grande que la pantalla
        java.awt.Dimension pantalla
                = java.awt.Toolkit.getDefaultToolkit().getScreenSize();

        setSize(
                Math.min(getWidth(), pantalla.width - 50),
                Math.min(getHeight(), pantalla.height - 80)
        );

        setLocationRelativeTo(null);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtIdPropietario = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaPropietarios = new javax.swing.JTable();
        btnMenu = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        jLabel1.setText("PETCARE 360 - REGISTRO DE PROPIETARIOS");

        jLabel2.setText("Nombre completo:");

        jLabel3.setText("Teléfono:");

        jLabel4.setText("\tCorreo electrónico:");

        jLabel5.setText("Dirección:");

        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnModificar.setText("MODIFICAR");
        btnModificar.addActionListener(this::btnModificarActionPerformed);

        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        jLabel6.setText("ID del propietario: ");

        tablaPropietarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Teléfono", "Correo", "Dirección"
            }
        ));
        tablaPropietarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaPropietariosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablaPropietarios);

        btnMenu.setText("VOLVER AL MENÚ");
        btnMenu.addActionListener(this::btnMenuActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2))
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardar)
                        .addGap(18, 18, 18)
                        .addComponent(btnModificar)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLimpiar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnMenu))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel1)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(1, 1, 1)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel5))
                                    .addGap(35, 35, 35)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtNombre)
                                        .addComponent(txtTelefono)
                                        .addComponent(txtCorreo)
                                        .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addGap(18, 18, 18)
                                    .addComponent(txtIdPropietario, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(23, 23, 23))))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnMenu))
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtIdPropietario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed

        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String direccion = txtDireccion.getText().trim();

        if (nombre.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "El nombre del propietario es obligatorio."
            );
            return;
        }

        boolean registrado = propietarioDAO.registrar(
                nombre,
                telefono,
                correo,
                direccion
        );

        if (registrado) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "¡Propietario registrado correctamente!"
            );

            txtNombre.setText("");
            txtTelefono.setText("");
            txtCorreo.setText("");
            txtDireccion.setText("");

            cargarTablaPropietarios();

        } else {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el propietario. Verifica los datos y la conexión."
            );
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed

        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");

        txtNombre.requestFocus();
        // TODO add your handling code here:
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed

        try {
            int id = Integer.parseInt(txtIdPropietario.getText().trim());

            ModeloPadre.Propietario propietario
                    = propietarioDAO.buscarPorId(id);

            if (propietario != null) {

                txtNombre.setText(propietario.getNombre());
                txtTelefono.setText(propietario.getTelefono());
                txtCorreo.setText(propietario.getCorreo());
                txtDireccion.setText(propietario.getDireccion());

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Propietario encontrado."
                );

            } else {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "No se encontró ningún propietario con ese ID."
                );
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Introduce un ID numérico válido."
            );
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed

        try {
            int id = Integer.parseInt(txtIdPropietario.getText().trim());

            String nombre = txtNombre.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String direccion = txtDireccion.getText().trim();

            if (nombre.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "El nombre del propietario es obligatorio."
                );
                return;
            }

            ModeloPadre.Propietario propietario
                    = new ModeloPadre.Propietario(
                            nombre,
                            telefono,
                            correo,
                            direccion
                    );

            propietario.setIdPropietario(id);

            boolean actualizado = propietarioDAO.actualizar(propietario);

            if (actualizado) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "¡Propietario modificado correctamente!"
                );
                cargarTablaPropietarios();
            } else {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "No se pudo modificar el propietario."
                );
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Primero busca un propietario con un ID válido."
            );
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed

        try {
            int id = Integer.parseInt(txtIdPropietario.getText().trim());

            int confirmacion = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás segura de que deseas eliminar este propietario?",
                    "Confirmar eliminación",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {

                boolean eliminado = propietarioDAO.eliminar(id);

                if (eliminado) {
                    javax.swing.JOptionPane.showMessageDialog(
                            this,
                            "¡Propietario eliminado correctamente!"
                    );

                    txtIdPropietario.setText("");
                    txtNombre.setText("");
                    txtTelefono.setText("");
                    txtCorreo.setText("");
                    txtDireccion.setText("");

                    cargarTablaPropietarios();

                } else {
                    javax.swing.JOptionPane.showMessageDialog(
                            this,
                            "No se pudo eliminar el propietario."
                    );
                }
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Primero busca un propietario con un ID válido."
            );
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void tablaPropietariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaPropietariosMouseClicked

        int fila = tablaPropietarios.getSelectedRow();

        if (fila >= 0) {

            txtIdPropietario.setText(
                    tablaPropietarios.getValueAt(fila, 0).toString()
            );

            txtNombre.setText(
                    tablaPropietarios.getValueAt(fila, 1).toString()
            );

            txtTelefono.setText(
                    tablaPropietarios.getValueAt(fila, 2).toString()
            );

            txtCorreo.setText(
                    tablaPropietarios.getValueAt(fila, 3).toString()
            );

            txtDireccion.setText(
                    tablaPropietarios.getValueAt(fila, 4).toString()
            );
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_tablaPropietariosMouseClicked

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        // TODO add your handling code here:
        MenuPrincipal menu = new MenuPrincipal();
        menu.setLocationRelativeTo(null);
        menu.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_btnMenuActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmPropietarios().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnModificar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tablaPropietarios;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtIdPropietario;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables

}
