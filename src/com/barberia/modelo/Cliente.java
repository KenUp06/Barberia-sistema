package com.barberia.modelo;

import java.time.LocalDate;

/**
 * Clase que representa la entidad Cliente en el sistema de barbería
 * @author Aprendiz SENA
 */
public class Cliente {
    
    // Atributos de la clase
    private int idCliente;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private LocalDate fechaRegistro;
    private boolean estadoActivo;
    
    // Constructores
    public Cliente() {
        this.fechaRegistro = LocalDate.now();
        this.estadoActivo = true;
    }
    
    public Cliente(int idCliente, String nombreCompleto, String telefono, String email) {
        this.idCliente = idCliente;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
        this.fechaRegistro = LocalDate.now();
        this.estadoActivo = true;
    }
    
    // Métodos Getters y Setters
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public boolean isEstadoActivo() {
        return estadoActivo;
    }
    
    public void setEstadoActivo(boolean estadoActivo) {
        this.estadoActivo = estadoActivo;
    }
    
    @Override
    public String toString() {
        return String.format("Cliente [ID: %d, Nombre: %s, Teléfono: %s, Email: %s]", 
                idCliente, nombreCompleto, telefono, email);
    }
}