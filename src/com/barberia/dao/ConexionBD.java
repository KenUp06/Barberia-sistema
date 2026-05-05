package com.barberia.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexión con la base de datos MySQL
 * @author Aprendiz SENA
 * @version 1.0
 */
public class ConexionBD {
    
    // Constantes de conexión
    private static final String URL_BD = "jdbc:mysql://localhost:3306/barberia_db";
    private static final String USUARIO_BD = "root";
    private static final String CONTRASENA_BD = "idaisai";
    
    private static Connection conexion = null;
    
    /**
     * Obtiene una conexión única a la base de datos (Singleton)
     * @return Connection objeto de conexión
     */
    public static Connection obtenerConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(URL_BD, USUARIO_BD, CONTRASENA_BD);
                System.out.println("✓ Conexión establecida correctamente");
            }
            return conexion;
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Error: Driver JDBC no encontrado");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("✗ Error al conectar con la base de datos");
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Cierra la conexión con la base de datos
     */
    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("✓ Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.err.println("✗ Error al cerrar la conexión");
            e.printStackTrace();
        }
    }
}