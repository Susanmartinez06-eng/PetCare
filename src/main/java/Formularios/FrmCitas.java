
package Formularios;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class FrmCitas extends JFrame {

    private JTextField txtIdCita;
    private JTextField txtIdMascota;
    private JTextField txtIdVeterinario;
    private JTextField txtFecha;
    private JTextField txtHora;
    private JTextField txtMotivo;

    private JComboBox<String> cmbEstado;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnMenu;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);
    private final Color BLANCO = Color.WHITE;

    public FrmCitas() {

        setTitle("PETCARE 360 - Programación de Citas");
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
            "PROGRAMACIÓN DE CITAS VETERINARIAS",
            SwingConstants.CENTER
        );
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
            "Registro y control de citas para mascotas",
            SwingConstants.CENTER
        );
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(90, 110, 115));

        encabezado.add(titulo);
        encabezado.add(subtitulo);

        principal.add(encabezado, BorderLayout.NORTH);

        // PANEL DE CAMPOS
        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setBackground(BLANCO);
        panelCampos.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 230, 233)
                ),
                new EmptyBorder(25, 30, 25, 30)
            )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 12, 9, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtIdCita = crearTexto();
        txtIdMascota = crearTexto();
        txtIdVeterinario = crearTexto();
        txtFecha = crearTexto();
        txtHora = crearTexto();
        txtMotivo = crearTexto();

        txtIdCita.setEditable(false);
        txtIdCita.setBackground(new Color(240, 245, 246));

        cmbEstado = new JComboBox<>(new String[]{
            "Pendiente",
            "Confirmada",
            "Atendida",
            "Cancelada"
        });
        cmbEstado.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbEstado.setPreferredSize(new Dimension(300, 38));

        agregarTituloSeccion(panelCampos, gbc, "INFORMACIÓN DE LA CITA", 0);

        agregarCampo(panelCampos, gbc, "ID de cita:", txtIdCita, 1);
        agregarCampo(panelCampos, gbc, "ID de mascota:", txtIdMascota, 2);
        agregarCampo(panelCampos, gbc, "ID de veterinario:", txtIdVeterinario, 3);
        agregarCampo(panelCampos, gbc, "Fecha (AAAA-MM-DD):", txtFecha, 4);
        agregarCampo(panelCampos, gbc, "Hora (HH:MM):", txtHora, 5);
        agregarCampo(panelCampos, gbc, "Motivo de la cita:", txtMotivo, 6);
        agregarCampo(panelCampos, gbc, "Estado de la cita:", cmbEstado, 7);

        principal.add(panelCampos, BorderLayout.CENTER);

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

        btnGuardar.addActionListener(e -> guardarCita());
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

    private void guardarCita() {

        String idMascota = txtIdMascota.getText().trim();
        String idVeterinario = txtIdVeterinario.getText().trim();
        String fecha = txtFecha.getText().trim();
        String hora = txtHora.getText().trim();
        String motivo = txtMotivo.getText().trim();
        String estado = cmbEstado.getSelectedItem().toString();

        if (idMascota.isEmpty() || idVeterinario.isEmpty()
                || fecha.isEmpty() || hora.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Completa el ID de mascota, ID de veterinario, fecha y hora."
            );
            return;
        }

        try {
            int mascota = Integer.parseInt(idMascota);
            int veterinario = Integer.parseInt(idVeterinario);

            LocalDateTime fechaHora = LocalDateTime.parse(
                fecha + "T" + hora
            );

            String sql = "INSERT INTO citas "
                + "(id_mascota, id_veterinario, fecha_hora, motivo, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

            try (Connection conexion =
                    BdConexion.Conexion.conectar();
                 PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setInt(1, mascota);
                ps.setInt(2, veterinario);
                ps.setTimestamp(3, Timestamp.valueOf(fechaHora));

                if (motivo.isEmpty()) {
                    ps.setNull(4, java.sql.Types.VARCHAR);
                } else {
                    ps.setString(4, motivo);
                }

                ps.setString(5, estado);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "¡La cita se registró correctamente!",
                    "PETCARE 360",
                    JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Los ID de mascota y veterinario deben ser números enteros."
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
                "No se pudo registrar la cita:\n" + ex.getMessage(),
                "Error de registro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarCampos() {
        txtIdCita.setText("");
        txtIdMascota.setText("");
        txtIdVeterinario.setText("");
        txtFecha.setText("");
        txtHora.setText("");
        txtMotivo.setText("");
        cmbEstado.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmCitas().setVisible(true);
        });
    }
    
}
//ss