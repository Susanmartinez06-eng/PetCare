
package Formularios;

import javax.swing.*;
import javax.swing.border.*;
import com.toedter.calendar.JDateChooser;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;

public class FrmVacunas extends JFrame {

    private JTextField txtIdVacuna;
    private JTextField txtIdMascota;
    private JTextField txtIdVeterinario;
    private JTextField txtNombreVacuna;

    private JDateChooser calendarioAplicacion;
    private JDateChooser calendarioProximaAplicacion;

    private JTextArea txtObservaciones;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);
    private final Color BLANCO = Color.WHITE;

    public FrmVacunas() {

        setTitle("PETCARE 360 | Control de Vacunas");
        setSize(850, 700);
        setMinimumSize(new Dimension(800, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel principal = new JPanel(new BorderLayout(20, 20));
        principal.setBackground(FONDO);
        principal.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        // ENCABEZADO
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(FONDO);

        JLabel titulo = new JLabel(
                "CONTROL DE VACUNAS",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
                "Registro y seguimiento de vacunación de mascotas",
                SwingConstants.CENTER
        );

        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(100, 120, 125));

        encabezado.add(titulo, BorderLayout.CENTER);
        encabezado.add(subtitulo, BorderLayout.SOUTH);

        principal.add(encabezado, BorderLayout.NORTH);

        // PANEL DE INFORMACIÓN
        JPanel contenido = new JPanel(new GridBagLayout());
        contenido.setBackground(BLANCO);

        contenido.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(210, 230, 233),
                                1,
                                true
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 30, 20, 30
                        )
                )
        );

        // CAMPOS DE TEXTO
        txtIdVacuna = crearTexto();
        txtIdMascota = crearTexto();
        txtIdVeterinario = crearTexto();
        txtNombreVacuna = crearTexto();

        txtObservaciones = crearArea();

        txtIdVacuna.setEditable(false);
        txtIdVacuna.setBackground(new Color(240, 245, 246));

        // CALENDARIO DE APLICACIÓN
        calendarioAplicacion = new JDateChooser();
        calendarioAplicacion.setDateFormatString("yyyy-MM-dd");
        calendarioAplicacion.setPreferredSize(
                new Dimension(300, 38)
        );
        calendarioAplicacion.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );
        calendarioAplicacion.setDate(null);

        // CALENDARIO DE PRÓXIMA APLICACIÓN
        calendarioProximaAplicacion = new JDateChooser();
        calendarioProximaAplicacion.setDateFormatString("yyyy-MM-dd");
        calendarioProximaAplicacion.setPreferredSize(
                new Dimension(300, 38)
        );
        calendarioProximaAplicacion.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );
        calendarioProximaAplicacion.setDate(null);

        // CONFIGURACIÓN DE LA TABLA DE CAMPOS
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        agregarTituloSeccion(
                contenido,
                gbc,
                0,
                "DATOS DE VACUNACIÓN"
        );

        agregarCampo(
                contenido,
                gbc,
                1,
                "ID de vacuna",
                txtIdVacuna
        );

        agregarCampo(
                contenido,
                gbc,
                2,
                "ID de mascota",
                txtIdMascota
        );

        agregarCampo(
                contenido,
                gbc,
                3,
                "ID de veterinario (opcional)",
                txtIdVeterinario
        );

        agregarCampo(
                contenido,
                gbc,
                4,
                "Nombre de vacuna",
                txtNombreVacuna
        );

        agregarCampo(
                contenido,
                gbc,
                5,
                "Fecha de aplicación",
                calendarioAplicacion
        );

        agregarCampo(
                contenido,
                gbc,
                6,
                "Próxima aplicación (opcional)",
                calendarioProximaAplicacion
        );

        agregarTituloSeccion(
                contenido,
                gbc,
                7,
                "INFORMACIÓN ADICIONAL"
        );

        agregarCampo(
                contenido,
                gbc,
                8,
                "Observaciones",
                new JScrollPane(txtObservaciones)
        );

        principal.add(contenido, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 10)
        );

        panelBotones.setBackground(FONDO);

        btnGuardar = crearBoton("GUARDAR", AZUL);
        btnLimpiar = crearBoton("LIMPIAR", VERDE);
        btnCerrar = crearBoton(
                "CERRAR",
                new Color(110, 125, 130)
        );

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        principal.add(panelBotones, BorderLayout.SOUTH);

        // EVENTOS
        btnGuardar.addActionListener(e -> guardarVacuna());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        add(principal);
    }

    // CREAR CAMPOS DE TEXTO
    private JTextField crearTexto() {

        JTextField campo = new JTextField();

        campo.setPreferredSize(new Dimension(300, 38));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        campo.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(190, 215, 220),
                                1,
                                true
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 10, 5, 10
                        )
                )
        );

        return campo;
    }

    // CREAR ÁREA DE TEXTO
    private JTextArea crearArea() {

        JTextArea area = new JTextArea(3, 20);

        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );

        return area;
    }

    // CREAR BOTONES
    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto);

        boton.setPreferredSize(new Dimension(145, 42));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }

    // TÍTULO DE SECCIÓN
    private void agregarTituloSeccion(
            JPanel panel,
            GridBagConstraints gbc,
            int fila,
            String texto
    ) {

        JLabel titulo = new JLabel(texto);

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titulo.setForeground(AZUL);

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.insets = new Insets(12, 8, 8, 8);

        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(7, 8, 7, 8);
    }

    // AGREGAR CAMPOS
    private void agregarCampo(
            JPanel panel,
            GridBagConstraints gbc,
            int fila,
            String texto,
            JComponent componente
    ) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 13));
        etiqueta.setForeground(new Color(65, 85, 90));

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0.35;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(etiqueta, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        gbc.fill = GridBagConstraints.BOTH;

        panel.add(componente, gbc);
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

    // GUARDAR VACUNA
    private void guardarVacuna() {

        if (txtIdMascota.getText().trim().isEmpty()
                || txtNombreVacuna.getText().trim().isEmpty()
                || calendarioAplicacion.getDate() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Completa el ID de mascota, nombre de vacuna "
                    + "y fecha de aplicación."
            );

            return;
        }

        try {

            int idMascota = Integer.parseInt(
                    txtIdMascota.getText().trim()
            );

            Date fechaAplicacion = convertirFecha(
                    calendarioAplicacion.getDate()
            );

            Date fechaProxima = convertirFecha(
                    calendarioProximaAplicacion.getDate()
            );

            String idVeterinarioTexto =
                    txtIdVeterinario.getText().trim();

            Integer idVeterinario = idVeterinarioTexto.isEmpty()
                    ? null
                    : Integer.valueOf(idVeterinarioTexto);

            String sql = "INSERT INTO vacunas "
                    + "(id_mascota, id_veterinario, nombre_vacuna, "
                    + "fecha_aplicacion, proxima_aplicacion, observaciones) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (
                    Connection conexion = BdConexion.Conexion.conectar();
                    PreparedStatement ps = conexion.prepareStatement(sql)
            ) {

                ps.setInt(1, idMascota);

                if (idVeterinario == null) {
                    ps.setNull(2, java.sql.Types.INTEGER);
                } else {
                    ps.setInt(2, idVeterinario);
                }

                ps.setString(
                        3,
                        txtNombreVacuna.getText().trim()
                );

                ps.setDate(4, fechaAplicacion);
                ps.setDate(5, fechaProxima);

                ps.setString(
                        6,
                        txtObservaciones.getText().trim()
                );

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "¡Vacuna registrada correctamente!",
                        "PETCARE 360",
                        JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Los ID deben contener solamente números."
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al guardar la vacuna: "
                    + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // LIMPIAR CAMPOS
    private void limpiarCampos() {

        txtIdVacuna.setText("");
        txtIdMascota.setText("");
        txtIdVeterinario.setText("");
        txtNombreVacuna.setText("");

        calendarioAplicacion.setDate(null);
        calendarioProximaAplicacion.setDate(null);

        txtObservaciones.setText("");
    }

    // EJECUTAR FORMULARIO
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new FrmVacunas().setVisible(true)
        );
    }
}
//js