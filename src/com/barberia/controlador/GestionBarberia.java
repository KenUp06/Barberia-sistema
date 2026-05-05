package com.barberia.controlador;

import com.barberia.dao.*;
import com.barberia.modelo.*;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que gestiona el flujo del programa
 */
public class GestionBarberia {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final ClienteDAO clienteDAO = new ClienteDAO();
    
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("  SISTEMA DE GESTIÓN BARBERÍA");
        System.out.println("=================================");
        
        // Probar conexión a la base de datos
        if (ConexionBD.obtenerConexion() == null) {
            System.err.println("No se pudo establecer conexión. Saliendo...");
            return;
        }
        
        // Menú principal
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    insertarCliente();
                    break;
                case 2:
                    consultarCliente();
                    break;
                case 3:
                    consultarTodosClientes();
                    break;
                case 4:
                    actualizarCliente();
                    break;
                case 5:
                    eliminarCliente();
                    break;
                case 0:
                    System.out.println("¡Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 0);
        
        // Cerrar conexión
        ConexionBD.cerrarConexion();
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Insertar Cliente");
        System.out.println("2. Consultar Cliente por ID");
        System.out.println("3. Consultar Todos los Clientes");
        System.out.println("4. Actualizar Cliente");
        System.out.println("5. Eliminar Cliente");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void insertarCliente() {
        System.out.println("\n--- INSERTAR NUEVO CLIENTE ---");
        
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        Cliente cliente = new Cliente(0, nombre, telefono, email);
        
        if (clienteDAO.insertarCliente(cliente)) {
            System.out.println("Cliente registrado exitosamente con ID: " + cliente.getIdCliente());
        } else {
            System.out.println("Error al registrar el cliente.");
        }
    }
    
    private static void consultarCliente() {
        System.out.println("\n--- CONSULTAR CLIENTE POR ID ---");
        System.out.print("Ingrese el ID del cliente: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        Cliente cliente = clienteDAO.consultarClientePorId(id);
        
        if (cliente != null) {
            System.out.println("\nDatos del cliente:");
            System.out.println("ID: " + cliente.getIdCliente());
            System.out.println("Nombre: " + cliente.getNombreCompleto());
            System.out.println("Teléfono: " + cliente.getTelefono());
            System.out.println("Email: " + cliente.getEmail());
            System.out.println("Fecha Registro: " + cliente.getFechaRegistro());
        } else {
            System.out.println("No se encontró cliente con ID: " + id);
        }
    }
    
    private static void consultarTodosClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ACTIVOS ---");
        
        List<Cliente> clientes = clienteDAO.consultarTodosClientes();
        
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            System.out.println("\n" + String.format("%-5s %-25s %-15s %-25s", 
                    "ID", "NOMBRE", "TELÉFONO", "EMAIL"));
            System.out.println("------------------------------------------------------------");
            
            for (Cliente c : clientes) {
                System.out.println(String.format("%-5d %-25s %-15s %-25s",
                        c.getIdCliente(),
                        c.getNombreCompleto(),
                        c.getTelefono(),
                        c.getEmail()));
            }
            System.out.println("\nTotal: " + clientes.size() + " clientes");
        }
    }
    
    private static void actualizarCliente() {
        System.out.println("\n--- ACTUALIZAR CLIENTE ---");
        System.out.print("Ingrese el ID del cliente a actualizar: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        Cliente clienteExistente = clienteDAO.consultarClientePorId(id);
        
        if (clienteExistente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        
        System.out.println("Cliente actual: " + clienteExistente.getNombreCompleto());
        System.out.println("(Deje en blanco para mantener el valor actual)");
        
        System.out.print("Nuevo nombre [" + clienteExistente.getNombreCompleto() + "]: ");
        String nombre = scanner.nextLine();
        if (!nombre.trim().isEmpty()) {
            clienteExistente.setNombreCompleto(nombre);
        }
        
        System.out.print("Nuevo teléfono [" + clienteExistente.getTelefono() + "]: ");
        String telefono = scanner.nextLine();
        if (!telefono.trim().isEmpty()) {
            clienteExistente.setTelefono(telefono);
        }
        
        System.out.print("Nuevo email [" + clienteExistente.getEmail() + "]: ");
        String email = scanner.nextLine();
        if (!email.trim().isEmpty()) {
            clienteExistente.setEmail(email);
        }
        
        if (clienteDAO.actualizarCliente(clienteExistente)) {
            System.out.println("Cliente actualizado correctamente.");
        } else {
            System.out.println("Error al actualizar el cliente.");
        }
    }
    
    private static void eliminarCliente() {
        System.out.println("\n--- ELIMINAR CLIENTE ---");
        System.out.print("Ingrese el ID del cliente a eliminar: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        System.out.print("¿Está seguro? (S/N): ");
        String confirmacion = scanner.nextLine();
        
        if (confirmacion.equalsIgnoreCase("S")) {
            if (clienteDAO.eliminarCliente(id)) {
                System.out.println("Cliente eliminado correctamente.");
            } else {
                System.out.println("Error al eliminar el cliente.");
            }
        } else {
            System.out.println("Operación cancelada.");
        }
    }
}