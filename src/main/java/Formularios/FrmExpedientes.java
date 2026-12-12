
package Formularios;

import javax.swing.*;
import javax.swing.border.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class FrmExpedientes extends JFrame {

    private JTextField txtIdExpediente;
    private JTextField txtIdMascota;

    private JDateChooser calendarioFecha;

    private JTextArea txtAntecedentes;
    private JTextArea txtAlergias;
    private JTextArea txtObservaciones;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);
    private final Color BLANCO = Color.WHITE;

    public FrmExpedientes() {

        setTitle("PETCARE 360 | Historial Médico");
        setSize(850, 720);
        setMinimumSize(new Dimension(800, 680));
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
            "HISTORIAL MÉDICO",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
            "Registro y seguimiento clínico de mascotas",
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
        contenido.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(210, 230, 233), 1, true),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        txtIdExpediente = crearTexto();
        txtIdMascota = crearTexto();

        txtIdExpediente.setEditable(false);
        txtIdExpediente.setBackground(new Color(240, 245, 246));

        // CALENDARIO
        calendarioFecha = new JDateChooser();
        calendarioFecha.setDateFormatString("yyyy-MM-dd");
        calendarioFecha.setPreferredSize(new Dimension(300, 38));
        calendarioFecha.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtAntecedentes = crearArea();
        txtAlergias = crearArea();
        txtObservaciones = crearArea();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        agregarTituloSeccion(
            contenido, gbc, 0, "DATOS DEL EXPEDIENTE"
        );

        agregarCampo(
            contenido, gbc, 1,
            "ID del expediente", txtIdExpediente
        );

        agregarCampo(
            contenido, gbc, 2,
            "ID de mascota", txtIdMascota
        );

        agregarCampo(
            contenido, gbc, 3,
            "Fecha de apertura", calendarioFecha
        );

        agregarTituloSeccion(
            contenido, gbc, 4, "INFORMACIÓN MÉDICA"
        );

        agregarCampo(
            contenido, gbc, 5,
            "Antecedentes", new JScrollPane(txtAntecedentes)
        );

        agregarCampo(
            contenido, gbc, 6,
            "Alergias", new JScrollPane(txtAlergias)
        );

        agregarCampo(
            contenido, gbc, 7,
            "Observaciones", new JScrollPane(txtObservaciones)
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
            "CERRAR", new Color(110, 125, 130)
        );

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        principal.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarExpediente());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        add(principal);
    }

    private JTextField crearTexto() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(300, 38));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(190, 215, 220), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return campo;
    }

    private JTextArea crearArea() {
        JTextArea area = new JTextArea(3, 20);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        return area;
    }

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
        gbc.insets = new Insets(15, 8, 8, 8);

        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(9, 8, 9, 8);
    }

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

    private void guardarExpediente() {

        if (txtIdMascota.getText().trim().isEmpty()
                || calendarioFecha.getDate() == null) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa el ID de mascota y selecciona la fecha."
            );

            return;
        }

        try {

            int idMascota = Integer.parseInt(
                txtIdMascota.getText().trim()
            );

            java.util.Date fechaSeleccionada =
                calendarioFecha.getDate();

            Date fecha = new Date(
                fechaSeleccionada.getTime()
            );

            String sql = "INSERT INTO expedientes "
                + "(id_mascota, fecha_apertura, antecedentes, alergias, observaciones) "
                + "VALUES (?, ?, ?, ?, ?)";

            try (
                Connection conexion = BdConexion.Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)
            ) {

                ps.setInt(1, idMascota);
                ps.setDate(2, fecha);

                ps.setString(
                    3,
                    txtAntecedentes.getText().trim().isEmpty()
                        ? null : txtAntecedentes.getText().trim()
                );

                ps.setString(
                    4,
                    txtAlergias.getText().trim().isEmpty()
                        ? null : txtAlergias.getText().trim()
                );

                ps.setString(
                    5,
                    txtObservaciones.getText().trim().isEmpty()
                        ? null : txtObservaciones.getText().trim()
                );

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "¡Expediente guardado correctamente!",
                    "PETCARE 360",
                    JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "El ID de mascota debe ser numérico."
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Error al guardar: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarCampos() {
        txtIdExpediente.setText("");
        txtIdMascota.setText("");
        calendarioFecha.setDate(null);
        txtAntecedentes.setText("");
        txtAlergias.setText("");
        txtObservaciones.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new FrmExpedientes().setVisible(true)
        );
    }
}
//js