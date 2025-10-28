package com.example.Modulo_Familiar.controladores;

import com.example.Modulo_Familiar.modelos.Familiar;
import com.example.Modulo_Familiar.servicios.FamiliarServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/familiares")
public class FamiliarControlador {
    @Autowired
    FamiliarServicio servicio;

    @PostMapping
    public ResponseEntity<?>operacionGuardado(@RequestBody Familiar datos){
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.guardarFamiliar(datos));
        } catch (Exception error) {
            return  ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
    @GetMapping
    public ResponseEntity<?>operacionBuscarTodos(){
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.buscarTodosLosFamiliares());
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

}
