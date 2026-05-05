package com.barberia.dao;

import com.barberia.modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para operaciones CRUD de Cliente en la base de datos
 */
public class ClienteDAO {
    
    // Consultas SQL preparadas
    private static final String INSERTAR_CLIENTE = 
        "INSERT INTO clientes (nombre_completo, telefono, email, fecha_registro) VALUES (?, ?, ?, ?)";
    
    private static final String CONSULTAR_CLIENTE_ID = 
        "SELECT * FROM clientes WHERE id_cliente = ?";
    
    private static final String CONSULTAR_TODOS = 
        "SELECT * FROM clientes WHERE estado = 1 ORDER BY nombre_completo";
    
    private static final String ACTUALIZAR_CLIENTE = 
        "UPDATE clientes SET nombre_completo = ?, telefono = ?, email = ? WHERE id_cliente = ?";
    
    private static final String ELIMINAR_CLIENTE = 
        "UPDATE clientes SET estado = 0 WHERE id_cliente = ?";
    
    /**
     * INSERTAR: Registra un nuevo cliente en la base de datos
     */
    public boolean insertarCliente(Cliente cliente) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(INSERTAR_CLIENTE, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, cliente.getNombreCompleto());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getEmail());
            ps.setDate(4, Date.valueOf(cliente.getFechaRegistro()));
            
            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    cliente.setIdCliente(rs.getInt(1));
                }
                System.out.println("✓ Cliente insertado correctamente. ID: " + cliente.getIdCliente());
                return true;
            }
            return false;
            
        } catch (SQLException e) {
            System.err.println("✗ Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * CONSULTAR POR ID: Busca un cliente por su identificador
     */
    public Cliente consultarClientePorId(int idCliente) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_CLIENTE_ID)) {
            
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return mapearCliente(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Error al consultar cliente: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * CONSULTAR TODOS: Lista todos los clientes activos
     */
    public List<Cliente> consultarTodosClientes() {
        List<Cliente> listaClientes = new ArrayList<>();
        
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CONSULTAR_TODOS);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                listaClientes.add(mapearCliente(rs));
            }
            System.out.println("✓ Se encontraron " + listaClientes.size() + " clientes");
            
        } catch (SQLException e) {
            System.err.println("✗ Error al consultar clientes: " + e.getMessage());
        }
        return listaClientes;
    }
    
    /**
     * ACTUALIZAR: Modifica los datos de un cliente existente
     */
    public boolean actualizarCliente(Cliente cliente) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ACTUALIZAR_CLIENTE)) {
            
            ps.setString(1, cliente.getNombreCompleto());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getEmail());
            ps.setInt(4, cliente.getIdCliente());
            
            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("✓ Cliente actualizado correctamente. ID: " + cliente.getIdCliente());
                return true;
            }
            return false;
            
        } catch (SQLException e) {
            System.err.println("✗ Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * ELIMINAR (Lógico): Desactiva un cliente (no lo borra físicamente)
     */
    public boolean eliminarCliente(int idCliente) {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ELIMINAR_CLIENTE)) {
            
            ps.setInt(1, idCliente);
            
            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("✓ Cliente eliminado correctamente. ID: " + idCliente);
                return true;
            }
            return false;
            
        } catch (SQLException e) {
            System.err.println("✗ Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Método privado para mapear ResultSet a objeto Cliente
     */
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(rs.getInt("id_cliente"));
        cliente.setNombreCompleto(rs.getString("nombre_completo"));
        cliente.setTelefono(rs.getString("telefono"));
        cliente.setEmail(rs.getString("email"));
        cliente.setFechaRegistro(rs.getDate("fecha_registro").toLocalDate());
        cliente.setEstadoActivo(rs.getBoolean("estado"));
        return cliente;
    }
}