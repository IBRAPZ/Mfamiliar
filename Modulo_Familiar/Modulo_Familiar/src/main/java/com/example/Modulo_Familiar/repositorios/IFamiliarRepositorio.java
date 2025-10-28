package com.example.Modulo_Familiar.repositorios;

import com.example.Modulo_Familiar.modelos.Familiar;
import com.example.Modulo_Familiar.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IFamiliarRepositorio extends JpaRepository<Familiar, Integer> {

    Optional<Familiar> findByNombre(String nombre);
    List<Familiar> findByNombreContaining(String nombre);
    Optional<Familiar> findByCorreo(String correo);
    List<Familiar>findByCorreoStartingWith(String correo);



}
