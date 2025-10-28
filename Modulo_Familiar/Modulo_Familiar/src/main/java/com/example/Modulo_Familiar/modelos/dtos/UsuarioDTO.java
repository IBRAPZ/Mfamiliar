package com.example.Modulo_Familiar.modelos.dtos;

import com.example.Modulo_Familiar.ayudas.RolesUsuario;

public class UsuarioDTO {

    private Integer id;
    private String nombre;
    private String correo;
    private RolesUsuario rol;
    private String contraseña;

    // 🔽 Campos adicionales para el resumen académico
    private String documento;
    private String grado;
    private Double promedio;
    private String resumenAcademico;
    private String materias; // Se envía como JSON (String)

    public UsuarioDTO() {
    }

    public UsuarioDTO(Integer id, String nombre, String correo, RolesUsuario rol,
                      String documento, String grado, Double promedio,
                      String resumenAcademico, String materias) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
        this.documento = documento;
        this.grado = grado;
        this.promedio = promedio;
        this.resumenAcademico = resumenAcademico;
        this.materias = materias;
    }

    // 🧩 Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public RolesUsuario getRol() {
        return rol;
    }

    public void setRol(RolesUsuario rol) {
        this.rol = rol;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    public Double getPromedio() {
        return promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }

    public String getResumenAcademico() {
        return resumenAcademico;
    }

    public void setResumenAcademico(String resumenAcademico) {
        this.resumenAcademico = resumenAcademico;
    }

    public String getMaterias() {
        return materias;
    }

    public void setMaterias(String materias) {
        this.materias = materias;
    }
}
