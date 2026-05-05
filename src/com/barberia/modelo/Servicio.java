package com.barberia.modelo;

/**
 * Clase que representa la entidad Servicio en el sistema de barbería
 * @author Aprendiz SENA
 * @version 1.0
 */
public class Servicio {

    private int    idServicio;
    private String nombreServicio;
    private String descripcion;
    private double precio;
    private int    duracionMinutos;
    private boolean estadoActivo;

    // ── Constructores ──────────────────────────────────────────────────────────

    public Servicio() {
        this.estadoActivo = true;
    }

    public Servicio(int idServicio, String nombreServicio, double precio, int duracionMinutos) {
        this.idServicio      = idServicio;
        this.nombreServicio  = nombreServicio;
        this.precio          = precio;
        this.duracionMinutos = duracionMinutos;
        this.estadoActivo    = true;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────────

    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    public boolean isEstadoActivo() { return estadoActivo; }
    public void setEstadoActivo(boolean estadoActivo) { this.estadoActivo = estadoActivo; }

    /** Calcula precio con descuento porcentual */
    public double calcularPrecioConDescuento(double porcentaje) {
        return this.precio - (this.precio * porcentaje / 100);
    }

    @Override
    public String toString() {
        return String.format("Servicio [ID: %d, Nombre: %s, Precio: $%.0f, Duración: %d min]",
                idServicio, nombreServicio, precio, duracionMinutos);
    }
}
