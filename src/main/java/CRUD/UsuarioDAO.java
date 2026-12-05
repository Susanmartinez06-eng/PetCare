/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import BdConexion.Conexion;
import ModeloPadre.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;
import java.security.MessageDigest;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author amy10
 */
public class UsuarioDAO {

    public boolean registrar(Usuario usuario) {

        String sql = "INSERT INTO usuarios "
                + "(id_rol, nombre, usuario, correo, contrasena) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar()) {

            con.setAutoCommit(false);

            try {

                int idUsuario;

                try (PreparedStatement ps = con.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, usuario.getIdRol());
                    ps.setString(2, usuario.getNombre());
                    ps.setString(3, usuario.getUsuario());
                    ps.setString(4, usuario.getCorreo());
                    ps.setString(5, encriptarContrasena(usuario.getPassword()));

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (rs.next()) {
                            idUsuario = rs.getInt(1);
                        } else {
                            throw new SQLException(
                                    "No se pudo obtener el ID del usuario");
                        }
                    }
                }

                if (usuario.getIdRol() == 2) {

                    String sqlVeterinario = "INSERT INTO veterinarios "
                            + "(id_usuario, nombre) VALUES (?, ?)";

                    try (PreparedStatement psVet
                            = con.prepareStatement(sqlVeterinario)) {

                        psVet.setInt(1, idUsuario);
                        psVet.setString(2, usuario.getNombre());

                        psVet.executeUpdate();
                    }
                }

                con.commit();
                return true;

            } catch (Exception e) {

                con.rollback();
                throw e;
            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null, "Error al registrar usuario: " + e.getMessage()
            );

            return false;
        }
    }
    
    


    public Usuario iniciarSesion(String usuario, String contrasena) {

        String sql = "SELECT id_usuario, id_rol, nombre, usuario, correo, "
                + "contrasena, estado FROM usuarios "
                + "WHERE usuario = ? AND estado = 1";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String contrasenaGuardada = rs.getString("contrasena");

                    String[] partes = contrasenaGuardada.split(":");

                    byte[] salt = Base64.getDecoder().decode(partes[0]);
                    byte[] hashGuardado = Base64.getDecoder().decode(partes[1]);

                    KeySpec spec = new PBEKeySpec(
                            contrasena.toCharArray(), salt, 65536, 256
                    );

                    SecretKeyFactory factory
                            = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

                    byte[] hashIngresado
                            = factory.generateSecret(spec).getEncoded();

                    if (MessageDigest.isEqual(hashGuardado, hashIngresado)) {

                        Usuario usuarioEncontrado = new Usuario();

                        usuarioEncontrado.setIdUsuario(rs.getInt("id_usuario"));
                        usuarioEncontrado.setIdRol(rs.getInt("id_rol"));
                        usuarioEncontrado.setNombre(rs.getString("nombre"));
                        usuarioEncontrado.setUsuario(rs.getString("usuario"));
                        usuarioEncontrado.setCorreo(rs.getString("correo"));
                        usuarioEncontrado.setEstado(rs.getInt("estado"));

                        return usuarioEncontrado;
                    }
                }

            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null, "Error al iniciar sesión: " + e.getMessage()
            );
        }

        return null;
    }

    private String encriptarContrasena(String contrasena) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        KeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(), salt, 65536, 256
        );

        SecretKeyFactory factory
                = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder().encodeToString(hash);
    }
}
