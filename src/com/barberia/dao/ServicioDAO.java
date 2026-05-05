package com.barberia.dao;

import com.barberia.modelo.Servicio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para operaciones CRUD de Servicio en la base de datos
 * @author Aprendiz SENA
 * @version 1.0
 */
public class ServicioDAO {

    private static final String INSERTAR_SERVICIO =
        "INSERT INTO servicios (nombre_servicio, descripcion, precio, duracion_minutos) VALUES (?, ?, ?, ?)";

    private static final String CONSULTAR_SERVICIO_ID =
        "SELECT * FROM servicios WHERE id_servicio = ?";

    private static final String CONSULTAR_TODOS =
        "SELECT * FROM servicios WHERE estado_activo = 1 ORDER BY nombre_servicio";

    private static final String ACTUALIZAR_SERVICIO =
        "UPDATE servicios SET nombre_servicio = ?, descripcion = ?, precio = ?, duracion_minutos = ? WHERE id_servicio = ?";

    private static final String ELIMINAR_SERVICIO =
        "UPDATE servicios SET estado_activo = 0 WHERE id_servicio = ?";

    // ── INSERTAR ───────────────────────────────────────────────────────────────

    /**
     * Registra un nuevo servicio en la base de datos
     */
    public boolean insertarServicio(Servicio servicio) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(INSERTAR_SERVICIO, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, servicio.getNombreServicio());
            ps.setString(2, servicio.getDescripcion());
            ps.setDouble(3, servicio.getPrecio());
            ps.setInt(4, servicio.getDuracionMinutos());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) servicio.setIdServicio(rs.getInt(1));
                System.out.println("✓ Servicio insertado. ID: " + servicio.getIdServicio());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al insertar servicio: " + e.getMessage());
            return false;
        }
    }

    // ── CONSULTAR POR ID ───────────────────────────────────────────────────────

    /**
     * Busca un servicio por su identificador
     */
    public Servicio consultarServicioPorId(int idServicio) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_SERVICIO_ID)) {

            ps.setInt(1, idServicio);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearServicio(rs);

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar servicio: " + e.getMessage());
        }
        return null;
    }

    // ── CONSULTAR TODOS ────────────────────────────────────────────────────────

    /**
     * Lista todos los servicios activos
     */
    public List<Servicio> consultarTodosServicios() {
        List<Servicio> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_TODOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) lista.add(mapearServicio(rs));
            System.out.println("✓ Se encontraron " + lista.size() + " servicios");

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar servicios: " + e.getMessage());
        }
        return lista;
    }

    // ── ACTUALIZAR ─────────────────────────────────────────────────────────────

    /**
     * Modifica los datos de un servicio existente
     */
    public boolean actualizarServicio(Servicio servicio) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ACTUALIZAR_SERVICIO)) {

            ps.setString(1, servicio.getNombreServicio());
            ps.setString(2, servicio.getDescripcion());
            ps.setDouble(3, servicio.getPrecio());
            ps.setInt(4, servicio.getDuracionMinutos());
            ps.setInt(5, servicio.getIdServicio());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Servicio actualizado. ID: " + servicio.getIdServicio());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al actualizar servicio: " + e.getMessage());
            return false;
        }
    }

    // ── ELIMINAR (lógico) ──────────────────────────────────────────────────────

    /**
     * Desactiva un servicio (eliminación lógica)
     */
    public boolean eliminarServicio(int idServicio) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ELIMINAR_SERVICIO)) {

            ps.setInt(1, idServicio);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Servicio eliminado. ID: " + idServicio);
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al eliminar servicio: " + e.getMessage());
            return false;
        }
    }

    // ── BUSCAR POR RANGO DE PRECIO ─────────────────────────────────────────────

    /**
     * Busca servicios dentro de un rango de precio
     */
    public List<Servicio> buscarPorRangoPrecio(double precioMin, double precioMax) {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios WHERE precio BETWEEN ? AND ? AND estado_activo = 1";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, precioMin);
            ps.setDouble(2, precioMax);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearServicio(rs));

        } catch (SQLException e) {
            System.err.println("✗ Error al buscar servicios por precio: " + e.getMessage());
        }
        return lista;
    }

    // ── MAPEO ──────────────────────────────────────────────────────────────────

    private Servicio mapearServicio(ResultSet rs) throws SQLException {
        Servicio s = new Servicio();
        s.setIdServicio(rs.getInt("id_servicio"));
        s.setNombreServicio(rs.getString("nombre_servicio"));
        s.setDescripcion(rs.getString("descripcion"));
        s.setPrecio(rs.getDouble("precio"));
        s.setDuracionMinutos(rs.getInt("duracion_minutos"));
        s.setEstadoActivo(rs.getBoolean("estado_activo"));
        return s;
    }
}
