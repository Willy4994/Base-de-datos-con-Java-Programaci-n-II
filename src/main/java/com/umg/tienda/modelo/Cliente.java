package com.umg.tienda.modelo;

public class Cliente extends Persona {
    private String nit;
    private String email;

    public Cliente() {
    }

    public Cliente(int idCliente, String nit, String nombre,
                   String apellidos, String email) {
        super(idCliente, nombre, apellidos);
        this.nit = nit;
        this.email = email;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
