package com.example.Modulo_Familiar.modelos;

import com.example.Modulo_Familiar.ayudas.EstadoUsuario;
import com.example.Modulo_Familiar.ayudas.RolesUsuario;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "correo", nullable = false, unique = true, length = 80)
    private String correo;

    @Column(name = "contraseña", nullable = false, length = 10)
    private String contraseña;

    // 🔹 Estado con valor por defecto (soluciona el error)
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoUsuario estado = EstadoUsuario.Activo;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false)
    private RolesUsuario rol;

    // 🔽 Campos académicos
    @Column(name = "documento", length = 20)
    private String documento;

    @Column(name = "grado", length = 10)
    private String grado;

    @Column(name = "promedio")
    private Double promedio;

    @Lob
    @Column(name = "resumen_academico", length = 2000)
    private String resumenAcademico;

    @Lob
    @Column(name = "materias", length = 4000)
    private String materias; // JSON del mock

    // 🔗 Relación con Familiar
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "relacionentreusuarioyfamiliar")
    private Familiar familiar;

    // 🔨 Constructores
    public Usuario() {
        this.estado = EstadoUsuario.Activo; // ✅ Asignación por defecto
    }

    public Usuario(Integer id, String nombre, String correo, String contraseña,
                   EstadoUsuario estado, RolesUsuario rol,
                   String documento, String grado, Double promedio,
                   String resumenAcademico, String materias) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.estado = (estado != null) ? estado : EstadoUsuario.Activo; // ✅ Protección extra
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

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public EstadoUsuario getEstado() {
        return estado;
    }

    public void setEstado(EstadoUsuario estado) {
        this.estado = (estado != null) ? estado : EstadoUsuario.Activo;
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

    public Familiar getFamiliar() {
        return familiar;
    }

    public void setFamiliar(Familiar familiar) {
        this.familiar = familiar;
    }
}
