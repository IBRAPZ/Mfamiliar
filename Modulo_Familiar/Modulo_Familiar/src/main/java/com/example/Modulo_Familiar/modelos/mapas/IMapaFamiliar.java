package com.example.Modulo_Familiar.modelos.mapas;

import com.example.Modulo_Familiar.modelos.Familiar;
import com.example.Modulo_Familiar.modelos.dtos.FamiliarDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MapperConfig;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaFamiliar {
    IMapaFamiliar INSTANCE = Mappers.getMapper(IMapaFamiliar.class);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "parentesco", target = "parentesco")
    FamiliarDTO convertirADTO(Familiar familiar);
    List<FamiliarDTO> convertirListaDTO(List<Familiar>lista);
}
