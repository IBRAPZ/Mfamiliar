package com.example.Modulo_Familiar.modelos;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "familiares")
public class Familiar {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    private Integer id;
    @Column(name= "nombre", nullable = false,unique = false,length = 50)
    private String nombre;
    @Column(name= "correo", nullable = false,unique = true,length = 80)
    private String correo;
    @Column(name= "telefono", nullable = false,unique = true,length = 20)
    private String telefono;

    @Column(name = "parentesco", nullable = false, unique = true, length = 50)
    private String parentesco;

    /// Preguntar por este Usuario_id
    private Integer usuario_id;
///
    //3. En la tabla que tiene la FK configuro la relacion con la otra tabla
    @OneToOne
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id")
    @JsonManagedReference(value = "relacionentreusuarioyfamiliar")
    private Usuario usuario;

    public Familiar() {
    }

    public Familiar(Integer id, String nombre, String correo, String telefono, String parentesco, Integer usuario_id) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.parentesco = parentesco;
        this.usuario_id = usuario_id;
    }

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

    public Integer getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(Integer usuario_id) {
        this.usuario_id = usuario_id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
