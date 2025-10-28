package com.example.Modulo_Familiar.modelos.dtos;

public class FamiliarDTO {
    private String nombre;
    private String correo;
    private String telefono;
    private String parentesco;

    public FamiliarDTO() {
    }

    public FamiliarDTO(String nombre, String correo, String telefono, String parentesco) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.parentesco = parentesco;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }
}
