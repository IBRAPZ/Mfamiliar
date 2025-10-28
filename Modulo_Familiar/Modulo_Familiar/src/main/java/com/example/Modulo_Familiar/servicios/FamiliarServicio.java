package com.example.Modulo_Familiar.servicios;

import com.example.Modulo_Familiar.ayudas.MensajeError;
import com.example.Modulo_Familiar.modelos.Familiar;
import com.example.Modulo_Familiar.modelos.dtos.FamiliarDTO;
import com.example.Modulo_Familiar.modelos.mapas.IMapaFamiliar;
import com.example.Modulo_Familiar.repositorios.IFamiliarRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FamiliarServicio {


    @Autowired
    IFamiliarRepositorio repositorio;
    @Autowired
    IMapaFamiliar mapa;

    public FamiliarDTO guardarFamiliar(Familiar datosFamiliar)throws  Exception{
        try {
            return  mapa.convertirADTO(repositorio.save(datosFamiliar));

        }catch (Exception error){
            throw  new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion() +error.getMessage());
        }
    }
    public List<FamiliarDTO> buscarTodosLosFamiliares()throws  Exception{
        try {
            return mapa.convertirListaDTO(repositorio.findAll());

        }catch (Exception error){
            throw  new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion()+error.getMessage());
        }
    }
    public FamiliarDTO buscarPorCorreo(String correo)throws Exception{
        try {
            Optional<Familiar> familiarBuscado =this.repositorio.findByCorreo(correo);
            if (familiarBuscado.isPresent()){
                return mapa.convertirADTO(familiarBuscado.get());
            }else{
                throw new Exception(MensajeError.ERROR_FAMILIAR_NO_EXISTENTE.getDescripcion());
            }
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion()+error.getMessage());
        }
    }
    public List<FamiliarDTO>buscarFamiliarConNombre(String nombre)throws Exception{
        try {
            return mapa.convertirListaDTO(repositorio.findByNombreContaining(nombre));
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion()+error.getMessage());
        }
    }

}
