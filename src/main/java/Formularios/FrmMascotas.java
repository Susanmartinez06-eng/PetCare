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
public class FrmMascotas extends javax.swing.JFrame {

    private final CRUD.MascotaDAO mascotaDAO = new CRUD.MascotaDAO();
    private final CRUD.PropietarioDAO propietarioDAO = new CRUD.PropietarioDAO();
    private javax.swing.table.DefaultTableModel modeloTabla;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmMascotas.class.getName());

    /**
     * Creates new form FrmMascotas
     */
    public FrmMascotas() {
    initComponents();
    aplicarEstilo();
    agregarScroll();
    configurarTabla();
    cargarPropietarios();
    cargarTablaMascotas();
    agregarBotonMenu();
    this.setExtendedState(JFrame.MAXIMIZED_BOTH);
}
private void agregarBotonMenu() {

    

    estilizarBoton(btnMenu, new java.awt.Color(27, 94, 59));

    btnMenu.addActionListener(e -> {
        MenuPrincipal menu = new MenuPrincipal();
        menu.setExtendedState(JFrame.MAXIMIZED_BOTH);
        menu.setLocationRelativeTo(null);
        menu.setVisible(true);
        dispose();
    });

    pnlDatosMascota.add(btnMenu);

    pnlDatosMascota.revalidate();
    pnlDatosMascota.repaint();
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
    
    
private void aplicarEstilo() {

    java.awt.Color fondo = new java.awt.Color(239, 248, 250);
    java.awt.Color azul = new java.awt.Color(35, 116, 135);
    java.awt.Color verde = new java.awt.Color(73, 165, 145);
    java.awt.Color blanco = java.awt.Color.WHITE;

    // Fondo principal
    getContentPane().setBackground(fondo);

    // Paneles
    pnlDatosMascota.setBackground(blanco);
    pnlMascotasRegistradas.setBackground(blanco);

    pnlDatosMascota.setBorder(
        javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createLineBorder(azul, 2),
            " DATOS DE LA MASCOTA ",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15),
            azul
        )
    );

    pnlMascotasRegistradas.setBorder(
        javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createLineBorder(verde, 2),
            " MASCOTAS REGISTRADAS ",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15),
            verde
        )
    );

    // Títulos
    jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
    jLabel1.setForeground(azul);

    jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
    jLabel2.setForeground(azul);

    // Etiquetas
    javax.swing.JLabel[] etiquetas = {
        jLabel3, jLabel4, jLabel5, jLabel6, jLabel7,
        jLabel8, jLabel9, jLabel10, jLabel11, jLabel12
    };

    for (javax.swing.JLabel etiqueta : etiquetas) {
        etiqueta.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        etiqueta.setForeground(new java.awt.Color(55, 75, 85));
    }

    // Campos de texto
    javax.swing.JTextField[] campos = {
        txtIdMascota, txtNombre, txtRaza,
        txtFechaNacimiento, txtPeso, txtColor
    };

    for (javax.swing.JTextField campo : campos) {
        campo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        campo.setBackground(blanco);
        campo.setForeground(new java.awt.Color(45, 60, 65));
        campo.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(190, 215, 220)
                ),
                javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8)
            )
        );
    }

    // Listas desplegables
    javax.swing.JComboBox<?>[] listas = {
        cmbPropietario, cmbEspecie, cmbSexo
    };

    for (javax.swing.JComboBox<?> lista : listas) {
        lista.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        lista.setBackground(blanco);
        lista.setForeground(new java.awt.Color(45, 60, 65));
    }

    // Observaciones
    txtObservaciones.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
    txtObservaciones.setBackground(blanco);
    txtObservaciones.setForeground(new java.awt.Color(45, 60, 65));
    txtObservaciones.setLineWrap(true);
    txtObservaciones.setWrapStyleWord(true);

    // Botones
    estilizarBoton(btnGuardar, verde);
    estilizarBoton(btnModificar, azul);
    estilizarBoton(btnEliminar, new java.awt.Color(190, 75, 75));
    estilizarBoton(btnBuscar, azul);
    estilizarBoton(btnLimpiar, new java.awt.Color(105, 125, 135));

    // Tabla
    tablaMascotas.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
    tablaMascotas.setRowHeight(30);
    tablaMascotas.setSelectionBackground(new java.awt.Color(190, 230, 230));
    tablaMascotas.setSelectionForeground(new java.awt.Color(35, 65, 75));
    tablaMascotas.setGridColor(new java.awt.Color(220, 235, 238));
    tablaMascotas.setShowHorizontalLines(true);
    tablaMascotas.setShowVerticalLines(false);

    tablaMascotas.getTableHeader().setFont(
        new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13)
    );
    tablaMascotas.getTableHeader().setBackground(azul);
    tablaMascotas.getTableHeader().setForeground(blanco);
    tablaMascotas.getTableHeader().setPreferredSize(
        new java.awt.Dimension(0, 35)
    );

    // Paneles de desplazamiento
    jScrollPane1.setBorder(
        javax.swing.BorderFactory.createLineBorder(
            new java.awt.Color(190, 215, 220)
        )
    );

    jScrollPane2.setBorder(
        javax.swing.BorderFactory.createLineBorder(
            new java.awt.Color(190, 215, 220)
        )
    );
}

private void estilizarBoton(
        javax.swing.JButton boton,
        java.awt.Color color) {

    boton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
    boton.setBackground(color);
    boton.setForeground(java.awt.Color.WHITE);
    boton.setFocusPainted(false);
    boton.setBorder(
        javax.swing.BorderFactory.createEmptyBorder(10, 16, 10, 16)
    );
    boton.setCursor(
        new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
    );
}


    private void configurarTabla() {

        modeloTabla = new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID", "Nombre", "Propietario",
                    "Especie", "Raza", "Sexo"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaMascotas.setModel(modeloTabla);
    }

    private void cargarTablaMascotas() {

        modeloTabla.setRowCount(0);

        java.util.List<ModeloPadre.Mascota> mascotas
                = mascotaDAO.listar();

        java.util.List<ModeloPadre.Propietario> propietarios
                = propietarioDAO.listar();

        for (ModeloPadre.Mascota mascota : mascotas) {

            String nombrePropietario = "No encontrado";

            for (ModeloPadre.Propietario propietario : propietarios) {

                if (propietario.getIdPropietario()
                        == mascota.getIdPropietario()) {

                    nombrePropietario = propietario.getNombre();
                    break;
                }
            }

            modeloTabla.addRow(new Object[]{
                mascota.getIdMascota(),
                mascota.getNombre(),
                nombrePropietario,
                mascota.getEspecie(),
                mascota.getRaza(),
                mascota.getSexo()
            });
        }
    }

    private void cargarPropietarios() {

        cmbPropietario.removeAllItems();

        java.util.List<ModeloPadre.Propietario> propietarios
                = propietarioDAO.listar();

        for (ModeloPadre.Propietario propietario : propietarios) {

            cmbPropietario.addItem(
                    propietario.getIdPropietario()
                    + " - "
                    + propietario.getNombre()
            );
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDatosMascota = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtIdMascota = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbPropietario = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbEspecie = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtRaza = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbSexo = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtFechaNacimiento = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtObservaciones = new javax.swing.JTextArea();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        pnlMascotasRegistradas = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaMascotas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("PETCARE 360 - REGISTRO DE MASCOTAS");

        pnlDatosMascota.setBackground(new java.awt.Color(255, 255, 255));
        pnlDatosMascota.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de la Mascota"));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("DATOS DE LA MASCOTA");

        jLabel3.setText("ID de mascotas");

        txtIdMascota.setEditable(false);

        jLabel4.setText("Propietario: ");

        cmbPropietario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setText("Nombre: ");

        jLabel6.setText("Especie:");

        cmbEspecie.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Perro", "Gato", "Ave", "Conejo", "Reptil", "Otro" }));

        jLabel7.setText("Raza:");

        jLabel8.setText("Sexo:");

        cmbSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Macho", "Hembra" }));

        jLabel9.setText("Fecha de nacimiento:");

        jLabel10.setText("Peso ( Kg ):");

        jLabel11.setText("Color:");

        jLabel12.setText("Observaciones: ");

        txtObservaciones.setColumns(20);
        txtObservaciones.setRows(5);
        jScrollPane1.setViewportView(txtObservaciones);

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

        btnMenu.setText("VOLVER AL MENÚ");
        btnMenu.addActionListener(this::btnMenuActionPerformed);

        javax.swing.GroupLayout pnlDatosMascotaLayout = new javax.swing.GroupLayout(pnlDatosMascota);
        pnlDatosMascota.setLayout(pnlDatosMascotaLayout);
        pnlDatosMascotaLayout.setHorizontalGroup(
            pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosMascotaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDatosMascotaLayout.createSequentialGroup()
                        .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre)
                            .addComponent(cmbEspecie, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtRaza)
                            .addComponent(cmbSexo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtFechaNacimiento)
                            .addComponent(txtPeso)
                            .addComponent(txtColor)
                            .addComponent(txtIdMascota)
                            .addComponent(cmbPropietario, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnlDatosMascotaLayout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addComponent(jLabel1)
                    .addGroup(pnlDatosMascotaLayout.createSequentialGroup()
                        .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnGuardar)
                            .addComponent(jLabel12))
                        .addGap(19, 19, 19)
                        .addComponent(btnModificar)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)
                        .addGap(18, 18, 18)
                        .addComponent(btnMenu)))
                .addGap(130, 130, 130))
        );
        pnlDatosMascotaLayout.setVerticalGroup(
            pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosMascotaLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtIdMascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cmbPropietario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtRaza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cmbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtFechaNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtColor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(pnlDatosMascotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnMenu))
                .addContainerGap(169, Short.MAX_VALUE))
        );

        pnlMascotasRegistradas.setBackground(new java.awt.Color(204, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setText("MASCOTAS REGISTRADAS");

        tablaMascotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Propietario", "Especie", "Raza", "Sexo"
            }
        ));
        tablaMascotas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaMascotasMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablaMascotas);

        javax.swing.GroupLayout pnlMascotasRegistradasLayout = new javax.swing.GroupLayout(pnlMascotasRegistradas);
        pnlMascotasRegistradas.setLayout(pnlMascotasRegistradasLayout);
        pnlMascotasRegistradasLayout.setHorizontalGroup(
            pnlMascotasRegistradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMascotasRegistradasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMascotasRegistradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMascotasRegistradasLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 734, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlMascotasRegistradasLayout.setVerticalGroup(
            pnlMascotasRegistradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMascotasRegistradasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 579, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlDatosMascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlMascotasRegistradas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlDatosMascota, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlMascotasRegistradas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {

            if (cmbPropietario.getSelectedItem() == null) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Seleccione un propietario.");
                return;
            }

            String propietarioSeleccionado
                    = cmbPropietario.getSelectedItem().toString();

            int idPropietario = Integer.parseInt(
                    propietarioSeleccionado.split(" - ", 2)[0]
            );

            String nombre = txtNombre.getText().trim();
            String especie = cmbEspecie.getSelectedItem().toString();
            String raza = txtRaza.getText().trim();
            String sexo = cmbSexo.getSelectedItem().toString();
            String fechaTexto = txtFechaNacimiento.getText().trim();
            double peso = Double.parseDouble(txtPeso.getText().trim());
            String color = txtColor.getText().trim();
            String observaciones = txtObservaciones.getText().trim();

            java.time.LocalDate fecha
                    = java.time.LocalDate.parse(
                            fechaTexto,
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
                    );

            ModeloPadre.Mascota mascota
                    = new ModeloPadre.Mascota(
                            idPropietario,
                            nombre,
                            especie,
                            raza,
                            sexo,
                            fecha,
                            peso,
                            color,
                            observaciones
                    );

            if (mascotaDAO.registrar(mascota)) {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "¡Mascota registrada correctamente!");

                cargarTablaMascotas();

            } else {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "No se pudo registrar la mascota. Revise los datos.");
            }

        } catch (NumberFormatException e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "El peso debe ser un número válido.");

        } catch (java.time.format.DateTimeParseException e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "La fecha debe tener el formato dd/MM/aaaa.");

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }   // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtIdMascota.setText("");
        txtNombre.setText("");
        txtRaza.setText("");
        txtFechaNacimiento.setText("");
        txtPeso.setText("");
        txtColor.setText("");
        txtObservaciones.setText("");

        if (cmbPropietario.getItemCount() > 0) {
            cmbPropietario.setSelectedIndex(0);
        }

        if (cmbEspecie.getItemCount() > 0) {
            cmbEspecie.setSelectedIndex(0);
        }

        if (cmbSexo.getItemCount() > 0) {
            cmbSexo.setSelectedIndex(0);
        }

        tablaMascotas.clearSelection();   // TODO add your handling code here:
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        try {

            String idTexto = txtIdMascota.getText().trim();

            if (idTexto.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Seleccione una mascota de la tabla.");
                return;
            }

            int idMascota = Integer.parseInt(idTexto);

            String propietarioSeleccionado
                    = cmbPropietario.getSelectedItem().toString();

            int idPropietario = Integer.parseInt(
                    propietarioSeleccionado.split(" - ", 2)[0]
            );

            String nombre = txtNombre.getText().trim();
            String especie = cmbEspecie.getSelectedItem().toString();
            String raza = txtRaza.getText().trim();
            String sexo = cmbSexo.getSelectedItem().toString();

            java.time.LocalDate fecha
                    = java.time.LocalDate.parse(
                            txtFechaNacimiento.getText().trim(),
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
                    );

            double peso = Double.parseDouble(txtPeso.getText().trim());
            String color = txtColor.getText().trim();
            String observaciones = txtObservaciones.getText().trim();

            ModeloPadre.Mascota mascota
                    = new ModeloPadre.Mascota(
                            idPropietario,
                            nombre,
                            especie,
                            raza,
                            sexo,
                            fecha,
                            peso,
                            color,
                            observaciones
                    );

            mascota.setIdMascota(idMascota);

            if (mascotaDAO.actualizar(mascota)) {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "¡Mascota modificada correctamente!");

                cargarTablaMascotas();

            } else {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "No se pudo modificar la mascota.");
            }

        } catch (NumberFormatException e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Verifique que el peso sea un número válido.");

        } catch (java.time.format.DateTimeParseException e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "La fecha debe tener el formato dd/MM/aaaa.");

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }    // TODO add your handling code here:
    }//GEN-LAST:event_btnModificarActionPerformed

    private void tablaMascotasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaMascotasMouseClicked
        int fila = tablaMascotas.getSelectedRow();

        if (fila >= 0) {

            int id = Integer.parseInt(
                    tablaMascotas.getValueAt(fila, 0).toString()
            );

            ModeloPadre.Mascota mascota
                    = mascotaDAO.buscarPorId(id);

            if (mascota != null) {

                txtIdMascota.setText(String.valueOf(mascota.getIdMascota()));

                txtNombre.setText(mascota.getNombre());

                cmbEspecie.setSelectedItem(mascota.getEspecie());

                txtRaza.setText(mascota.getRaza());

                cmbSexo.setSelectedItem(mascota.getSexo());

                if (mascota.getFechaNacimiento() != null) {
                    txtFechaNacimiento.setText(
                            mascota.getFechaNacimiento().format(
                                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
                            )
                    );
                } else {
                    txtFechaNacimiento.setText("");
                }

                txtPeso.setText(String.valueOf(mascota.getPeso()));

                txtColor.setText(mascota.getColor());

                txtObservaciones.setText(mascota.getObservaciones());

                for (int i = 0; i < cmbPropietario.getItemCount(); i++) {

                    String elemento = cmbPropietario.getItemAt(i);

                    if (elemento.startsWith(mascota.getIdPropietario() + " - ")) {
                        cmbPropietario.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }  // TODO add your handling code here:
    }//GEN-LAST:event_tablaMascotasMouseClicked

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {

            String idTexto = txtIdMascota.getText().trim();

            if (idTexto.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Seleccione una mascota de la tabla.");
                return;
            }

            int id = Integer.parseInt(idTexto);

            int respuesta = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro de eliminar esta mascota?",
                    "Confirmar eliminación",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (respuesta == javax.swing.JOptionPane.YES_OPTION) {

                if (mascotaDAO.eliminar(id)) {

                    javax.swing.JOptionPane.showMessageDialog(this,
                            "¡Mascota eliminada correctamente!");

                    cargarTablaMascotas();

                    btnLimpiarActionPerformed(null);

                } else {

                    javax.swing.JOptionPane.showMessageDialog(this,
                            "No se pudo eliminar la mascota.");
                }
            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }   // TODO add your handling code here:
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        try {

            String idTexto = javax.swing.JOptionPane.showInputDialog(
                    this,
                    "Ingrese el ID de la mascota que desea buscar:"
            );

            if (idTexto == null || idTexto.trim().isEmpty()) {
                return;
            }

            int id = Integer.parseInt(idTexto.trim());

            ModeloPadre.Mascota mascota
                    = mascotaDAO.buscarPorId(id);

            if (mascota != null) {

                txtIdMascota.setText(String.valueOf(mascota.getIdMascota()));
                txtNombre.setText(mascota.getNombre());
                cmbEspecie.setSelectedItem(mascota.getEspecie());
                txtRaza.setText(mascota.getRaza());
                cmbSexo.setSelectedItem(mascota.getSexo());

                if (mascota.getFechaNacimiento() != null) {
                    txtFechaNacimiento.setText(
                            mascota.getFechaNacimiento().format(
                                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
                            )
                    );
                } else {
                    txtFechaNacimiento.setText("");
                }

                txtPeso.setText(String.valueOf(mascota.getPeso()));
                txtColor.setText(mascota.getColor());
                txtObservaciones.setText(mascota.getObservaciones());

                for (int i = 0; i < cmbPropietario.getItemCount(); i++) {
                    String elemento = cmbPropietario.getItemAt(i);

                    if (elemento.startsWith(mascota.getIdPropietario() + " - ")) {
                        cmbPropietario.setSelectedIndex(i);
                        break;
                    }
                }

                javax.swing.JOptionPane.showMessageDialog(this,
                        "Mascota encontrada correctamente.");

            } else {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "No se encontró una mascota con ese ID.");
            }

        } catch (NumberFormatException e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Debe ingresar un ID numérico.");

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }  // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrmMascotas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnModificar;
    private javax.swing.JComboBox<String> cmbEspecie;
    private javax.swing.JComboBox<String> cmbPropietario;
    private javax.swing.JComboBox<String> cmbSexo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel pnlDatosMascota;
    private javax.swing.JPanel pnlMascotasRegistradas;
    private javax.swing.JTable tablaMascotas;
    private javax.swing.JTextField txtColor;
    private javax.swing.JTextField txtFechaNacimiento;
    private javax.swing.JTextField txtIdMascota;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextArea txtObservaciones;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtRaza;
    // End of variables declaration//GEN-END:variables
}
