package com.barberia.modelo;

/**
 * Clase que representa la entidad Usuario en el sistema de barbería
 * @author Aprendiz SENA
 * @version 1.0
 */
public class Usuario {

    private int    idUsuario;
    private String nombreUsuario;
    private String contrasena;
    private String rol;
    private String nombreCompleto;
    private boolean estadoActivo;

    // ── Constructores ──────────────────────────────────────────────────────────

    public Usuario() {
        this.estadoActivo = true;
    }

    public Usuario(int idUsuario, String nombreUsuario, String contrasena,
                   String rol, String nombreCompleto) {
        this.idUsuario      = idUsuario;
        this.nombreUsuario  = nombreUsuario;
        this.contrasena     = contrasena;
        this.rol            = rol;
        this.nombreCompleto = nombreCompleto;
        this.estadoActivo   = true;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────────

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public boolean isEstadoActivo() { return estadoActivo; }
    public void setEstadoActivo(boolean estadoActivo) { this.estadoActivo = estadoActivo; }

    /** Verifica si el usuario tiene permiso de administrador */
    public boolean tienePermiso(String permiso) {
        return "admin".equalsIgnoreCase(this.rol);
    }

    /** Verifica si las credenciales son válidas (uso básico sin hash) */
    public boolean autenticar(String usuario, String clave) {
        return this.nombreUsuario.equals(usuario) && this.contrasena.equals(clave);
    }

    @Override
    public String toString() {
        return String.format("Usuario [ID: %d, Usuario: %s, Rol: %s, Nombre: %s]",
                idUsuario, nombreUsuario, rol, nombreCompleto);
    }
}
