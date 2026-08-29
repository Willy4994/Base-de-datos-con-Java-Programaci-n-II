package com.umg.tienda.modelo;

import java.time.LocalDate;

public class Empleado extends Persona {
    private int idPuesto;
    private LocalDate fechaContratacion;

    public Empleado() {
    }

    public Empleado(int idEmpleado, int idPuesto, String nombre,
                    String apellidos, LocalDate fechaContratacion) {
        super(idEmpleado, nombre, apellidos);
        this.idPuesto = idPuesto;
        this.fechaContratacion = fechaContratacion;
    }

    public int getIdEmpleado() {
        return getId();
    }

    public void setIdEmpleado(int idEmpleado) {
        setId(idEmpleado);
    }

    public int getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(int idPuesto) {
        this.idPuesto = idPuesto;
    }

    public LocalDate getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(LocalDate fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "idEmpleado=" + getIdEmpleado() +
                ", idPuesto=" + idPuesto +
                ", nombre='" + getNombre() + '\'' +
                ", apellidos='" + getApellidos() + '\'' +
                ", fechaContratacion=" + fechaContratacion +
                '}';
    }
}
