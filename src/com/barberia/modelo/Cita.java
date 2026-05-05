package com.barberia.modelo;

import java.time.LocalDateTime;

/**
 * Clase que representa la entidad Cita en el sistema de barbería
 * @author Aprendiz SENA
 * @version 1.0
 */
public class Cita {

    private int           idCita;
    private int           idCliente;
    private int           idServicio;
    private LocalDateTime fechaCita;
    private String        estadoCita;
    private String        observaciones;

    // ── Constructores ──────────────────────────────────────────────────────────

    public Cita() {
        this.estadoCita = "pendiente";
    }

    public Cita(int idCita, int idCliente, int idServicio,
                LocalDateTime fechaCita, String estadoCita) {
        this.idCita      = idCita;
        this.idCliente   = idCliente;
        this.idServicio  = idServicio;
        this.fechaCita   = fechaCita;
        this.estadoCita  = estadoCita;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────────

    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

    public LocalDateTime getFechaCita() { return fechaCita; }
    public void setFechaCita(LocalDateTime fechaCita) { this.fechaCita = fechaCita; }

    public String getEstadoCita() { return estadoCita; }
    public void setEstadoCita(String estadoCita) { this.estadoCita = estadoCita; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    /** Cambia el estado de la cita */
    public void cambiarEstado(String nuevoEstado) {
        this.estadoCita = nuevoEstado;
    }

    /** Verifica si la cita está disponible (no cancelada ni completada) */
    public boolean verificarDisponibilidad() {
        return !"cancelada".equalsIgnoreCase(estadoCita)
            && !"completada".equalsIgnoreCase(estadoCita);
    }

    @Override
    public String toString() {
        return String.format("Cita [ID: %d, Cliente: %d, Servicio: %d, Fecha: %s, Estado: %s]",
                idCita, idCliente, idServicio, fechaCita, estadoCita);
    }
}
