
package Formularios;

import BdConexion.Conexion;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class FrmInventario extends JFrame {

    private JTextField txtNombre, txtCategoria, txtPrecio;
    private JTextField txtStock, txtStockMinimo;
    private JTextArea txtDescripcion;
    private JComboBox<String> cmbEstado;

    private final Color FONDO = new Color(239, 248, 250);
    private final Color AZUL = new Color(35, 116, 135);
    private final Color VERDE = new Color(73, 165, 145);

    public FrmInventario() {
        setTitle("PETCARE 360 - Inventario");
        setSize(1378, 772);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel principal = new JPanel(new BorderLayout(15, 15));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel titulo = new JLabel("GESTIÓN DE INVENTARIO");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titulo.setForeground(AZUL);

        JLabel subtitulo = new JLabel(
            "Registro y control de productos y existencias"
        );
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(Color.DARK_GRAY);

        JPanel encabezado = new JPanel(new GridLayout(2, 1, 3, 3));
        encabezado.setOpaque(false);
        encabezado.add(titulo);
        encabezado.add(subtitulo);

        JPanel contenido = new JPanel(new GridBagLayout());
        contenido.setBackground(Color.WHITE);
        contenido.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(215, 230, 233), 1, true),
            new EmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 10, 9, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel seccion = new JLabel("INFORMACIÓN DEL PRODUCTO");
        seccion.setFont(new Font("Segoe UI", Font.BOLD, 16));
        seccion.setForeground(VERDE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        contenido.add(seccion, gbc);

        gbc.gridwidth = 1;

        txtNombre = crearTexto();
        txtCategoria = crearTexto();
        txtPrecio = crearTexto();
        txtStock = crearTexto();
        txtStockMinimo = crearTexto();

        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setBorder(new EmptyBorder(8, 8, 8, 8));

        cmbEstado = new JComboBox<>(
            new String[]{"Activo", "Inactivo"}
        );
        cmbEstado.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbEstado.setPreferredSize(new Dimension(300, 38));

        agregarCampo(contenido, gbc, "Nombre del producto:", txtNombre, 1);
        agregarCampo(contenido, gbc, "Categoría:", txtCategoria, 2);
        agregarCampo(contenido, gbc, "Precio:", txtPrecio, 3);
        agregarCampo(contenido, gbc, "Existencias:", txtStock, 4);
        agregarCampo(contenido, gbc, "Stock mínimo:", txtStockMinimo, 5);
        agregarCampo(contenido, gbc, "Estado:", cmbEstado, 6);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.weightx = 0;
        contenido.add(crearEtiqueta("Descripción:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        JScrollPane scroll = new JScrollPane(txtDescripcion);
        scroll.setPreferredSize(new Dimension(300, 90));
        contenido.add(scroll, gbc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 10));
        botones.setOpaque(false);

        JButton btnGuardar = crearBoton("GUARDAR", AZUL);
        JButton btnLimpiar = crearBoton("LIMPIAR", VERDE);
        JButton btnMenu = crearBoton("VOLVER AL MENÚ", new Color(27, 94, 59));

        btnGuardar.addActionListener(e -> guardarProducto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnMenu.addActionListener(e -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.setExtendedState(JFrame.MAXIMIZED_BOTH);
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            dispose();
        });

        botones.add(btnGuardar);
        botones.add(btnLimpiar);
        botones.add(btnMenu);

        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(contenido, BorderLayout.CENTER);
        principal.add(botones, BorderLayout.SOUTH);

        add(principal);
    }

    private JTextField crearTexto() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(300, 38));
        return campo;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 13));
        etiqueta.setForeground(new Color(55, 75, 80));
        return etiqueta;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setPreferredSize(new Dimension(145, 42));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private void agregarCampo(
        JPanel panel,
        GridBagConstraints gbc,
        String texto,
        JComponent campo,
        int fila
    ) {
        gbc.gridy = fila;
        gbc.gridx = 0;
        gbc.weightx = 0;
        panel.add(crearEtiqueta(texto), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    private void guardarProducto() {

        String nombre = txtNombre.getText().trim();
        String categoria = txtCategoria.getText().trim();
        String descripcion = txtDescripcion.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Ingresa el nombre del producto."
            );
            txtNombre.requestFocus();
            return;
        }

        double precio;
        int stock;
        int stockMinimo;

        try {
            precio = txtPrecio.getText().trim().isEmpty()
                ? 0 : Double.parseDouble(txtPrecio.getText().trim());

            stock = txtStock.getText().trim().isEmpty()
                ? 0 : Integer.parseInt(txtStock.getText().trim());

            stockMinimo = txtStockMinimo.getText().trim().isEmpty()
                ? 0 : Integer.parseInt(txtStockMinimo.getText().trim());

            if (precio < 0 || stock < 0 || stockMinimo < 0) {
                JOptionPane.showMessageDialog(
                    this, "Los valores no pueden ser negativos."
                );
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Verifica que precio y existencias sean números válidos."
            );
            return;
        }

        int estado = cmbEstado.getSelectedItem().equals("Activo") ? 1 : 0;

        String sql = "INSERT INTO productos "
                + "(nombre, categoria, descripcion, precio, stock, "
                + "stock_minimo, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, categoria.isEmpty() ? null : categoria);
            ps.setString(3, descripcion.isEmpty() ? null : descripcion);
            ps.setDouble(4, precio);
            ps.setInt(5, stock);
            ps.setInt(6, stockMinimo);
            ps.setInt(7, estado);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                this,
                "¡Producto registrado correctamente!",
                "PETCARE 360",
                JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo registrar el producto:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtCategoria.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtStockMinimo.setText("");
        cmbEstado.setSelectedIndex(0);
        txtNombre.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmInventario().setVisible(true);
        });
    }
}
//s