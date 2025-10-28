package com.example.Modulo_Familiar.modelos.mapas;

import com.example.Modulo_Familiar.modelos.Usuario;
import com.example.Modulo_Familiar.modelos.dtos.UsuarioDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaUsuario {

    IMapaUsuario INSTANCE = Mappers.getMapper(IMapaUsuario.class);
    //Convertir una clase modelo en DTO

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "rol", target = "rol")
    UsuarioDTO convertirADTO(Usuario usuario);
    List<UsuarioDTO>convertirListaDTO(List<Usuario> lista);

}
