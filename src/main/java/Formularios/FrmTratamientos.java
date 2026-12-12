
package Formularios;

import BdConexion.Conexion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import com.toedter.calendar.JDateChooser;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;

public class FrmTratamientos extends JFrame {

    private JTextField txtIdTratamiento;
    private JTextField txtIdMascota;
    private JTextField txtIdVeterinario;
    private JTextField txtNombre;
    private JTextField txtMedicamento;
    private JTextField txtDosis;
    private JTextField txtEstado;

    private JDateChooser calendarioInicio;
    private JDateChooser calendarioFin;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);

    public FrmTratamientos() {

        setTitle("PETCARE 360 - Tratamientos");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(FONDO);
        setLayout(new BorderLayout());

        // ENCABEZADO
        JPanel encabezado = new JPanel();
        encabezado.setBackground(FONDO);
        encabezado.setLayout(
                new BoxLayout(encabezado, BoxLayout.Y_AXIS)
        );
        encabezado.setBorder(
                new EmptyBorder(25, 30, 15, 30)
        );

        JLabel titulo = new JLabel("GESTIÓN DE TRATAMIENTOS");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titulo.setForeground(AZUL);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel(
                "Registro y control de tratamientos médicos para mascotas"
        );
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(Color.DARK_GRAY);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(8));
        encabezado.add(subtitulo);

        add(encabezado, BorderLayout.NORTH);

        // PANEL PRINCIPAL
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 230, 233)
                        ),
                        new EmptyBorder(25, 30, 25, 30)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 10, 9, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel seccion = new JLabel(
                "Información del tratamiento"
        );
        seccion.setFont(new Font("Segoe UI", Font.BOLD, 18));
        seccion.setForeground(AZUL);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;

        panel.add(seccion, gbc);

        gbc.gridwidth = 1;

        // CAMPOS DE TEXTO
        txtIdTratamiento = crearTexto();
        txtIdTratamiento.setEditable(false);
        txtIdTratamiento.setBackground(new Color(240, 245, 246));

        txtIdMascota = crearTexto();
        txtIdVeterinario = crearTexto();
        txtNombre = crearTexto();
        txtMedicamento = crearTexto();
        txtDosis = crearTexto();
        txtEstado = crearTexto();

        txtEstado.setText("Activo");

        // CALENDARIO DE INICIO
        calendarioInicio = new JDateChooser();
        calendarioInicio.setDateFormatString("yyyy-MM-dd");
        calendarioInicio.setPreferredSize(
                new Dimension(250, 38)
        );
        calendarioInicio.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );
        calendarioInicio.setDate(null);

        // CALENDARIO DE FINALIZACIÓN
        calendarioFin = new JDateChooser();
        calendarioFin.setDateFormatString("yyyy-MM-dd");
        calendarioFin.setPreferredSize(
                new Dimension(250, 38)
        );
        calendarioFin.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );
        calendarioFin.setDate(null);

        // CAMPOS DEL FORMULARIO
        agregarCampo(
                panel, gbc,
                "ID tratamiento:",
                txtIdTratamiento, 1, 0
        );

        agregarCampo(
                panel, gbc,
                "ID mascota:",
                txtIdMascota, 1, 2
        );

        agregarCampo(
                panel, gbc,
                "ID veterinario:",
                txtIdVeterinario, 2, 0
        );

        agregarCampo(
                panel, gbc,
                "Nombre:",
                txtNombre, 2, 2
        );

        agregarCampo(
                panel, gbc,
                "Medicamento:",
                txtMedicamento, 3, 0
        );

        agregarCampo(
                panel, gbc,
                "Dosis:",
                txtDosis, 3, 2
        );

        agregarCampo(
                panel, gbc,
                "Fecha de inicio:",
                calendarioInicio, 4, 0
        );

        agregarCampo(
                panel, gbc,
                "Fecha de fin:",
                calendarioFin, 4, 2
        );

        agregarCampo(
                panel, gbc,
                "Estado:",
                txtEstado, 5, 0
        );

        // BOTONES
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 15)
        );

        panelBotones.setBackground(Color.WHITE);

        btnGuardar = crearBoton("GUARDAR", AZUL);
        btnLimpiar = crearBoton("LIMPIAR", VERDE);
        btnCerrar = crearBoton(
                "CERRAR",
                new Color(100, 115, 120)
        );

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(panelBotones, gbc);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(FONDO);
        contenedor.setBorder(
                new EmptyBorder(0, 25, 25, 25)
        );
        contenedor.add(panel, BorderLayout.CENTER);

        add(contenedor, BorderLayout.CENTER);

        // EVENTOS
        btnGuardar.addActionListener(e -> guardarTratamiento());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());
    }

    // CREAR CAMPOS DE TEXTO
    private JTextField crearTexto() {

        JTextField campo = new JTextField();

        campo.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        campo.setPreferredSize(
                new Dimension(250, 38)
        );

        return campo;
    }

    // CREAR BOTONES
    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto);

        boton.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        boton.setForeground(Color.WHITE);
        boton.setBackground(color);

        boton.setPreferredSize(
                new Dimension(145, 42)
        );

        boton.setFocusPainted(false);
        boton.setBorderPainted(false);

        boton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return boton;
    }

    // AGREGAR CAMPOS
    private void agregarCampo(
            JPanel panel,
            GridBagConstraints gbc,
            String etiqueta,
            JComponent campo,
            int fila,
            int columna
    ) {

        JLabel label = new JLabel(etiqueta);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(
                new Color(55, 75, 80)
        );

        gbc.gridy = fila;
        gbc.gridx = columna;
        gbc.weightx = 0.2;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(label, gbc);

        gbc.gridx = columna + 1;
        gbc.weightx = 0.8;

        panel.add(campo, gbc);
    }

    // CONVERTIR FECHA DEL CALENDARIO
    private Date convertirFecha(java.util.Date fecha) {

        if (fecha == null) {
            return null;
        }

        LocalDate fechaLocal = fecha.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        return Date.valueOf(fechaLocal);
    }

    // GUARDAR TRATAMIENTO
    private void guardarTratamiento() {

        String nombre = txtNombre.getText().trim();
        String idMascota = txtIdMascota.getText().trim();

        if (idMascota.isEmpty() || nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes ingresar el ID de la mascota "
                    + "y el nombre del tratamiento."
            );

            return;
        }

        try {

            int mascota = Integer.parseInt(idMascota);

            Integer veterinario = null;

            if (!txtIdVeterinario.getText().trim().isEmpty()) {
                veterinario = Integer.parseInt(
                        txtIdVeterinario.getText().trim()
                );
            }

            // CONVERTIR FECHAS
            Date fechaInicio = convertirFecha(
                    calendarioInicio.getDate()
            );

            Date fechaFin = convertirFecha(
                    calendarioFin.getDate()
            );

            // VALIDAR ORDEN DE FECHAS
            if (fechaInicio != null && fechaFin != null
                    && fechaFin.before(fechaInicio)) {

                JOptionPane.showMessageDialog(
                        this,
                        "La fecha de fin no puede ser anterior "
                        + "a la fecha de inicio."
                );

                return;
            }

            String sql = "INSERT INTO tratamientos "
                    + "(id_mascota, id_veterinario, nombre, medicamento, "
                    + "dosis, fecha_inicio, fecha_fin, estado) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (
                    Connection conexion = Conexion.conectar();
                    PreparedStatement pst = conexion.prepareStatement(sql)
            ) {

                pst.setInt(1, mascota);

                if (veterinario == null) {
                    pst.setNull(2, java.sql.Types.INTEGER);
                } else {
                    pst.setInt(2, veterinario);
                }

                pst.setString(3, nombre);

                String medicamento =
                        txtMedicamento.getText().trim();

                pst.setString(
                        4,
                        medicamento.isEmpty() ? null : medicamento
                );

                String dosis = txtDosis.getText().trim();

                pst.setString(
                        5,
                        dosis.isEmpty() ? null : dosis
                );

                if (fechaInicio == null) {
                    pst.setNull(6, java.sql.Types.DATE);
                } else {
                    pst.setDate(6, fechaInicio);
                }

                if (fechaFin == null) {
                    pst.setNull(7, java.sql.Types.DATE);
                } else {
                    pst.setDate(7, fechaFin);
                }

                String estado = txtEstado.getText().trim();

                pst.setString(
                        8,
                        estado.isEmpty() ? "Activo" : estado
                );

                pst.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "¡Tratamiento registrado correctamente!",
                        "PETCARE 360",
                        JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Los ID de mascota y veterinario "
                    + "deben ser números enteros."
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el tratamiento:\n"
                    + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // LIMPIAR CAMPOS
    private void limpiarCampos() {

        txtIdTratamiento.setText("");
        txtIdMascota.setText("");
        txtIdVeterinario.setText("");
        txtNombre.setText("");
        txtMedicamento.setText("");
        txtDosis.setText("");

        calendarioInicio.setDate(null);
        calendarioFin.setDate(null);

        txtEstado.setText("Activo");

        txtIdMascota.requestFocus();
    }

    // EJECUTAR FORMULARIO
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new FrmTratamientos().setVisible(true)
        );
    }
}
//js