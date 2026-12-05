/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Formularios;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class FrmVacunas extends JFrame {

    private JTextField txtIdVacuna;
    private JTextField txtIdMascota;
    private JTextField txtIdVeterinario;
    private JTextField txtNombreVacuna;
    private JTextField txtFechaAplicacion;
    private JTextField txtProximaAplicacion;

    private JTextArea txtObservaciones;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnMenu;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);
    private final Color BLANCO = Color.WHITE;

    public FrmVacunas() {

        setTitle("PETCARE 360 | Control de Vacunas");
        setSize(1378, 772);
        setMinimumSize(new Dimension(800, 650));
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel principal = new JPanel(new BorderLayout(20, 20));
        principal.setBackground(FONDO);
        principal.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35));

        // ENCABEZADO
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(FONDO);

        JLabel titulo = new JLabel(
                "CONTROL DE VACUNAS",
                SwingConstants.CENTER);

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
                "Registro y seguimiento de vacunación de mascotas",
                SwingConstants.CENTER);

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
                BorderFactory.createEmptyBorder(20, 30, 20, 30)));

        txtIdVacuna = crearTexto();
        txtIdMascota = crearTexto();
        txtIdVeterinario = crearTexto();
        txtNombreVacuna = crearTexto();
        txtFechaAplicacion = crearTexto();
        txtProximaAplicacion = crearTexto();

        txtObservaciones = crearArea();

        txtIdVacuna.setEditable(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        agregarTituloSeccion(contenido, gbc, 0, "DATOS DE VACUNACIÓN");

        agregarCampo(contenido, gbc, 1,
                "ID de vacuna", txtIdVacuna);

        agregarCampo(contenido, gbc, 2,
                "ID de mascota", txtIdMascota);

        agregarCampo(contenido, gbc, 3,
                "ID de veterinario (opcional)", txtIdVeterinario);

        agregarCampo(contenido, gbc, 4,
                "Nombre de vacuna", txtNombreVacuna);

        agregarCampo(contenido, gbc, 5,
                "Fecha de aplicación (AAAA-MM-DD)", txtFechaAplicacion);

        agregarCampo(contenido, gbc, 6,
                "Próxima aplicación (AAAA-MM-DD)", txtProximaAplicacion);

        agregarTituloSeccion(contenido, gbc, 7, "INFORMACIÓN ADICIONAL");

        agregarCampo(contenido, gbc, 8,
                "Observaciones", new JScrollPane(txtObservaciones));

        principal.add(contenido, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 10));

        panelBotones.setBackground(FONDO);

        btnGuardar = crearBoton("GUARDAR", AZUL);
        btnLimpiar = crearBoton("LIMPIAR", VERDE);
        btnMenu = crearBoton("VOLVER AL MENÚ", new Color(27, 94, 59));
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnMenu);

        principal.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarVacuna());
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

        campo.setPreferredSize(new Dimension(300, 38));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        campo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(190, 215, 220), 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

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
            JPanel panel, GridBagConstraints gbc,
            int fila, String texto) {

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

    private void agregarCampo(
            JPanel panel, GridBagConstraints gbc,
            int fila, String texto, JComponent componente) {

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

    private void guardarVacuna() {

        if (txtIdMascota.getText().trim().isEmpty()
                || txtNombreVacuna.getText().trim().isEmpty()
                || txtFechaAplicacion.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Completa el ID de mascota, nombre de vacuna "
                    + "y fecha de aplicación.");

            return;
        }

        try {

            int idMascota = Integer.parseInt(
                    txtIdMascota.getText().trim());

            Date fechaAplicacion = Date.valueOf(
                    txtFechaAplicacion.getText().trim());

            String proxima = txtProximaAplicacion.getText().trim();

            Date fechaProxima = proxima.isEmpty()
                    ? null : Date.valueOf(proxima);

            String idVeterinarioTexto
                    = txtIdVeterinario.getText().trim();

            Integer idVeterinario = idVeterinarioTexto.isEmpty()
                    ? null : Integer.valueOf(idVeterinarioTexto);

            String sql = "INSERT INTO vacunas "
                    + "(id_mascota, id_veterinario, nombre_vacuna, "
                    + "fecha_aplicacion, proxima_aplicacion, observaciones) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection conexion = BdConexion.Conexion.conectar(); PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, idMascota);

                if (idVeterinario == null) {
                    ps.setNull(2, java.sql.Types.INTEGER);
                } else {
                    ps.setInt(2, idVeterinario);
                }

                ps.setString(3, txtNombreVacuna.getText().trim());
                ps.setDate(4, fechaAplicacion);
                ps.setDate(5, fechaProxima);
                ps.setString(6, txtObservaciones.getText().trim());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "¡Vacuna registrada correctamente!");

                limpiarCampos();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Los ID deben contener solamente números.");

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                    "Revisa las fechas. Usa el formato AAAA-MM-DD.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error al guardar la vacuna: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {

        txtIdVacuna.setText("");
        txtIdMascota.setText("");
        txtIdVeterinario.setText("");
        txtNombreVacuna.setText("");
        txtFechaAplicacion.setText("");
        txtProximaAplicacion.setText("");
        txtObservaciones.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(()
                -> new FrmVacunas().setVisible(true));
    }

}
//k
