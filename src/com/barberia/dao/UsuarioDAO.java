package com.barberia.dao;

import com.barberia.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para operaciones CRUD de Usuario en la base de datos
 * @author Aprendiz SENA
 * @version 1.0
 */
public class UsuarioDAO {

    private static final String INSERTAR_USUARIO =
        "INSERT INTO usuarios (nombre_usuario, contrasena, rol, nombre_completo) VALUES (?, ?, ?, ?)";

    private static final String CONSULTAR_USUARIO_ID =
        "SELECT * FROM usuarios WHERE id_usuario = ?";

    private static final String CONSULTAR_USUARIO_USERNAME =
        "SELECT * FROM usuarios WHERE nombre_usuario = ? AND estado_activo = 1";

    private static final String CONSULTAR_TODOS =
        "SELECT * FROM usuarios WHERE estado_activo = 1 ORDER BY nombre_completo";

    private static final String ACTUALIZAR_USUARIO =
        "UPDATE usuarios SET nombre_usuario = ?, rol = ?, nombre_completo = ? WHERE id_usuario = ?";

    private static final String ELIMINAR_USUARIO =
        "UPDATE usuarios SET estado_activo = 0 WHERE id_usuario = ?";

    // ── INSERTAR ───────────────────────────────────────────────────────────────

    /**
     * Registra un nuevo usuario en la base de datos
     * @param usuario Objeto Usuario a insertar
     * @return true si la operación fue exitosa
     */
    public boolean insertarUsuario(Usuario usuario) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(INSERTAR_USUARIO, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, usuario.getNombreUsuario());
            ps.setString(2, usuario.getContrasena());
            ps.setString(3, usuario.getRol());
            ps.setString(4, usuario.getNombreCompleto());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) usuario.setIdUsuario(rs.getInt(1));
                System.out.println("✓ Usuario insertado. ID: " + usuario.getIdUsuario());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    // ── CONSULTAR POR ID ───────────────────────────────────────────────────────

    /**
     * Busca un usuario por su identificador
     * @param idUsuario ID del usuario
     * @return Objeto Usuario o null si no existe
     */
    public Usuario consultarUsuarioPorId(int idUsuario) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_USUARIO_ID)) {

            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearUsuario(rs);

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar usuario: " + e.getMessage());
        }
        return null;
    }

    // ── CONSULTAR POR USERNAME ─────────────────────────────────────────────────

    /**
     * Busca un usuario por su nombre de usuario (para login)
     * @param nombreUsuario Nombre de usuario
     * @return Objeto Usuario o null si no existe
     */
    public Usuario consultarUsuarioPorUsername(String nombreUsuario) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_USUARIO_USERNAME)) {

            ps.setString(1, nombreUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearUsuario(rs);

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar usuario: " + e.getMessage());
        }
        return null;
    }

    // ── CONSULTAR TODOS ────────────────────────────────────────────────────────

    /**
     * Lista todos los usuarios activos
     * @return Lista de usuarios activos
     */
    public List<Usuario> consultarTodosUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_TODOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) lista.add(mapearUsuario(rs));
            System.out.println("✓ Se encontraron " + lista.size() + " usuarios");

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar usuarios: " + e.getMessage());
        }
        return lista;
    }

    // ── ACTUALIZAR ─────────────────────────────────────────────────────────────

    /**
     * Modifica los datos de un usuario existente
     * @param usuario Objeto Usuario con datos actualizados
     * @return true si la operación fue exitosa
     */
    public boolean actualizarUsuario(Usuario usuario) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ACTUALIZAR_USUARIO)) {

            ps.setString(1, usuario.getNombreUsuario());
            ps.setString(2, usuario.getRol());
            ps.setString(3, usuario.getNombreCompleto());
            ps.setInt(4, usuario.getIdUsuario());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Usuario actualizado. ID: " + usuario.getIdUsuario());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    // ── ELIMINAR (lógico) ──────────────────────────────────────────────────────

    /**
     * Desactiva un usuario (eliminación lógica)
     * @param idUsuario ID del usuario a eliminar
     * @return true si la operación fue exitosa
     */
    public boolean eliminarUsuario(int idUsuario) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ELIMINAR_USUARIO)) {

            ps.setInt(1, idUsuario);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Usuario eliminado. ID: " + idUsuario);
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    // ── AUTENTICAR ─────────────────────────────────────────────────────────────

    /**
     * Valida las credenciales de acceso
     * @param nombreUsuario Nombre de usuario
     * @param contrasena    Contraseña
     * @return Objeto Usuario autenticado o null si falla
     */
    public Usuario autenticarUsuario(String nombreUsuario, String contrasena) {
        Usuario usuario = consultarUsuarioPorUsername(nombreUsuario);
        if (usuario != null && usuario.getContrasena().equals(contrasena)) {
            System.out.println("✓ Autenticación exitosa: " + nombreUsuario);
            return usuario;
        }
        System.out.println("✗ Credenciales incorrectas");
        return null;
    }

    // ── MAPEO ──────────────────────────────────────────────────────────────────

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setNombreUsuario(rs.getString("nombre_usuario"));
        u.setContrasena(rs.getString("contrasena"));
        u.setRol(rs.getString("rol"));
        u.setNombreCompleto(rs.getString("nombre_completo"));
        u.setEstadoActivo(rs.getBoolean("estado_activo"));
        return u;
    }
}
