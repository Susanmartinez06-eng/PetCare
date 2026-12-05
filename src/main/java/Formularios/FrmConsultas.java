
package Formularios;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class FrmConsultas extends JFrame {

    private JTextField txtIdConsulta;
    private JTextField txtIdCita;
    private JTextField txtIdMascota;
    private JTextField txtIdVeterinario;
    private JTextField txtFecha;
    private JTextField txtHora;
    private JTextField txtCosto;

    private JTextArea txtDiagnostico;
    private JTextArea txtObservaciones;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnMenu;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);
    private final Color BLANCO = Color.WHITE;

    public FrmConsultas() {

        setTitle("PETCARE 360 - Atención Veterinaria");
        setSize(1378, 772);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel principal = new JPanel(new BorderLayout(15, 15));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(20, 25, 20, 25));

        // ENCABEZADO
        JPanel encabezado = new JPanel(new GridLayout(2, 1, 5, 5));
        encabezado.setBackground(FONDO);

        JLabel titulo = new JLabel(
            "REGISTRO DE ATENCIÓN VETERINARIA",
            SwingConstants.CENTER
        );
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
            "Control de consultas y atención médica de mascotas",
            SwingConstants.CENTER
        );
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(90, 110, 115));

        encabezado.add(titulo);
        encabezado.add(subtitulo);

        principal.add(encabezado, BorderLayout.NORTH);

        // CAMPOS
        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setBackground(BLANCO);
        panelCampos.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 230, 233)
                ),
                new EmptyBorder(20, 30, 20, 30)
            )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtIdConsulta = crearTexto();
        txtIdCita = crearTexto();
        txtIdMascota = crearTexto();
        txtIdVeterinario = crearTexto();
        txtFecha = crearTexto();
        txtHora = crearTexto();
        txtCosto = crearTexto();

        txtIdConsulta.setEditable(false);
        txtIdConsulta.setBackground(new Color(240, 245, 246));

        txtDiagnostico = crearArea();
        txtObservaciones = crearArea();

        agregarTituloSeccion(
            panelCampos, gbc, "INFORMACIÓN DE LA CONSULTA", 0
        );

        agregarCampo(panelCampos, gbc, "ID de consulta:", txtIdConsulta, 1);
        agregarCampo(panelCampos, gbc, "ID de cita (opcional):", txtIdCita, 2);
        agregarCampo(panelCampos, gbc, "ID de mascota:", txtIdMascota, 3);
        agregarCampo(panelCampos, gbc, "ID de veterinario:", txtIdVeterinario, 4);
        agregarCampo(panelCampos, gbc, "Fecha (AAAA-MM-DD):", txtFecha, 5);
        agregarCampo(panelCampos, gbc, "Hora (HH:MM):", txtHora, 6);
        agregarCampo(panelCampos, gbc, "Costo de consulta:", txtCosto, 7);
        agregarCampo(panelCampos, gbc, "Diagnóstico:", new JScrollPane(txtDiagnostico), 8);
        agregarCampo(panelCampos, gbc, "Observaciones:", new JScrollPane(txtObservaciones), 9);

        JScrollPane scroll = new JScrollPane(panelCampos);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(FONDO);

        principal.add(scroll, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 18, 8)
        );
        panelBotones.setBackground(FONDO);

        btnGuardar = crearBoton("GUARDAR", AZUL);
        btnLimpiar = crearBoton("LIMPIAR", VERDE);
        btnMenu = crearBoton("VOLVER AL MENÚ", new Color(27, 94, 59));

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnMenu);

        principal.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarConsulta());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnMenu.addActionListener(e -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.setExtendedState(JFrame.MAXIMIZED_BOTH);
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            dispose();
        });

        add(principal);
    }

    private JTextField crearTexto() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(300, 38));
        return campo;
    }

    private JTextArea crearArea() {
        JTextArea area = new JTextArea(3, 20);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(BLANCO);
        boton.setBackground(color);
        boton.setPreferredSize(new Dimension(145, 42));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private void agregarTituloSeccion(
        JPanel panel,
        GridBagConstraints gbc,
        String texto,
        int fila
    ) {
        JLabel titulo = new JLabel(texto);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titulo.setForeground(AZUL);

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;
    }

    private void agregarCampo(
        JPanel panel,
        GridBagConstraints gbc,
        String etiqueta,
        JComponent componente,
        int fila
    ) {
        JLabel label = new JLabel(etiqueta);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(65, 85, 90));

        gbc.gridy = fila;
        gbc.gridx = 0;
        gbc.weightx = 0.35;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        panel.add(componente, gbc);
    }

    private void guardarConsulta() {

        String idCita = txtIdCita.getText().trim();
        String idMascota = txtIdMascota.getText().trim();
        String idVeterinario = txtIdVeterinario.getText().trim();
        String fecha = txtFecha.getText().trim();
        String hora = txtHora.getText().trim();
        String diagnostico = txtDiagnostico.getText().trim();
        String observaciones = txtObservaciones.getText().trim();
        String costoTexto = txtCosto.getText().trim();

        if (idMascota.isEmpty() || idVeterinario.isEmpty()
                || fecha.isEmpty() || hora.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Completa el ID de mascota, veterinario, fecha y hora."
            );
            return;
        }

        try {

            int mascota = Integer.parseInt(idMascota);
            int veterinario = Integer.parseInt(idVeterinario);

            LocalDateTime fechaHora = LocalDateTime.parse(
                fecha + "T" + hora
            );

            Integer cita = null;
            if (!idCita.isEmpty()) {
                cita = Integer.parseInt(idCita);
            }

            double costo = costoTexto.isEmpty()
                ? 0.00 : Double.parseDouble(costoTexto);

            if (costo < 0) {
                JOptionPane.showMessageDialog(
                    this, "El costo no puede ser negativo."
                );
                return;
            }

            String sql = "INSERT INTO consultas "
                + "(id_cita, id_mascota, id_veterinario, fecha, "
                + "diagnostico, observaciones, costo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection conexion =
                    BdConexion.Conexion.conectar();
                 PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                if (cita == null) {
                    ps.setNull(1, java.sql.Types.INTEGER);
                } else {
                    ps.setInt(1, cita);
                }

                ps.setInt(2, mascota);
                ps.setInt(3, veterinario);
                ps.setTimestamp(4, Timestamp.valueOf(fechaHora));

                if (diagnostico.isEmpty()) {
                    ps.setNull(5, java.sql.Types.LONGVARCHAR);
                } else {
                    ps.setString(5, diagnostico);
                }

                if (observaciones.isEmpty()) {
                    ps.setNull(6, java.sql.Types.LONGVARCHAR);
                } else {
                    ps.setString(6, observaciones);
                }

                ps.setDouble(7, costo);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "¡La consulta se registró correctamente!",
                    "PETCARE 360",
                    JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Los ID deben ser números enteros y el costo debe ser numérico."
            );

        } catch (java.time.format.DateTimeParseException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Verifica la fecha y la hora.\n"
                + "Fecha: AAAA-MM-DD\nHora: HH:MM"
            );

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo registrar la consulta:\n" + ex.getMessage(),
                "Error de registro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarCampos() {
        txtIdConsulta.setText("");
        txtIdCita.setText("");
        txtIdMascota.setText("");
        txtIdVeterinario.setText("");
        txtFecha.setText("");
        txtHora.setText("");
        txtCosto.setText("");
        txtDiagnostico.setText("");
        txtObservaciones.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmConsultas().setVisible(true);
        });
    }
    
}
//ld