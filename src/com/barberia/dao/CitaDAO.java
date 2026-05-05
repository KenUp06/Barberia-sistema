package com.barberia.dao;

import com.barberia.modelo.Cita;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para operaciones CRUD de Cita en la base de datos
 * @author Aprendiz SENA
 * @version 1.0
 */
public class CitaDAO {

    private static final String INSERTAR_CITA =
        "INSERT INTO citas (id_cliente, id_servicio, fecha_cita, estado_cita, observaciones) VALUES (?, ?, ?, ?, ?)";

    private static final String CONSULTAR_CITA_ID =
        "SELECT * FROM citas WHERE id_cita = ?";

    private static final String CONSULTAR_POR_CLIENTE =
        "SELECT * FROM citas WHERE id_cliente = ? ORDER BY fecha_cita DESC";

    private static final String CONSULTAR_POR_FECHA =
        "SELECT * FROM citas WHERE DATE(fecha_cita) = ? ORDER BY fecha_cita";

    private static final String ACTUALIZAR_CITA =
        "UPDATE citas SET fecha_cita = ?, estado_cita = ?, observaciones = ? WHERE id_cita = ?";

    private static final String CANCELAR_CITA =
        "UPDATE citas SET estado_cita = 'cancelada' WHERE id_cita = ?";

    // ── INSERTAR ───────────────────────────────────────────────────────────────

    /**
     * Registra una nueva cita en la base de datos
     */
    public boolean insertarCita(Cita cita, int idServicio) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(INSERTAR_CITA, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, cita.getIdCliente());
            ps.setInt(2, idServicio);
            ps.setTimestamp(3, Timestamp.valueOf(cita.getFechaCita()));
            ps.setString(4, cita.getEstadoCita());
            ps.setString(5, cita.getObservaciones());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) cita.setIdCita(rs.getInt(1));
                System.out.println("✓ Cita insertada. ID: " + cita.getIdCita());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al insertar cita: " + e.getMessage());
            return false;
        }
    }

    // ── CONSULTAR POR ID ───────────────────────────────────────────────────────

    /**
     * Busca una cita por su identificador
     */
    public Cita consultarCitaPorId(int idCita) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_CITA_ID)) {

            ps.setInt(1, idCita);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearCita(rs);

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar cita: " + e.getMessage());
        }
        return null;
    }

    // ── CONSULTAR POR CLIENTE ──────────────────────────────────────────────────

    /**
     * Lista todas las citas de un cliente específico
     */
    public List<Cita> consultarCitasPorCliente(int idCliente) {
        List<Cita> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_POR_CLIENTE)) {

            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearCita(rs));

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar citas del cliente: " + e.getMessage());
        }
        return lista;
    }

    // ── CONSULTAR POR FECHA ────────────────────────────────────────────────────

    /**
     * Lista todas las citas de una fecha específica
     */
    public List<Cita> consultarCitasPorFechaLocalDate(LocalDate fecha) {
        List<Cita> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_POR_FECHA)) {

            ps.setDate(1, Date.valueOf(fecha));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapearCita(rs));
            System.out.println("✓ Citas para " + fecha + ": " + lista.size());

        } catch (SQLException e) {
            System.err.println("✗ Error al consultar citas por fecha: " + e.getMessage());
        }
        return lista;
    }

    // ── ACTUALIZAR ─────────────────────────────────────────────────────────────

    /**
     * Modifica los datos de una cita existente
     */
    public boolean actualizarCita(Cita cita) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ACTUALIZAR_CITA)) {

            ps.setTimestamp(1, Timestamp.valueOf(cita.getFechaCita()));
            ps.setString(2, cita.getEstadoCita());
            ps.setString(3, cita.getObservaciones());
            ps.setInt(4, cita.getIdCita());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Cita actualizada. ID: " + cita.getIdCita());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al actualizar cita: " + e.getMessage());
            return false;
        }
    }

    // ── CANCELAR ──────────────────────────────────────────────────────────────

    /**
     * Cancela una cita cambiando su estado
     */
    public boolean cancelarCita(int idCita) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CANCELAR_CITA)) {

            ps.setInt(1, idCita);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Cita cancelada. ID: " + idCita);
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("✗ Error al cancelar cita: " + e.getMessage());
            return false;
        }
    }

    // ── VERIFICAR DISPONIBILIDAD ───────────────────────────────────────────────

    /**
     * Verifica si hay citas activas en una fecha y hora determinada
     */
    public boolean verificarDisponibilidad(LocalDateTime fechaHora) {
        String sql = "SELECT COUNT(*) FROM citas WHERE fecha_cita = ? AND estado_cita NOT IN ('cancelada','completada')";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(fechaHora));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) == 0;

        } catch (SQLException e) {
            System.err.println("✗ Error al verificar disponibilidad: " + e.getMessage());
        }
        return false;
    }

    // ── MAPEO ──────────────────────────────────────────────────────────────────

    private Cita mapearCita(ResultSet rs) throws SQLException {
        Cita c = new Cita();
        c.setIdCita(rs.getInt("id_cita"));
        c.setIdCliente(rs.getInt("id_cliente"));
        c.setIdServicio(rs.getInt("id_servicio"));
        c.setFechaCita(rs.getTimestamp("fecha_cita").toLocalDateTime());
        c.setEstadoCita(rs.getString("estado_cita"));
        c.setObservaciones(rs.getString("observaciones"));
        return c;
    }
}
