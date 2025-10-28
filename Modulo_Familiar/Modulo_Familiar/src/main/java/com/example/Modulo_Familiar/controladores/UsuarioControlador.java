package com.example.Modulo_Familiar.controladores;

import com.example.Modulo_Familiar.modelos.Usuario;
import com.example.Modulo_Familiar.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio servicio;

    // 🔹 Registrar un usuario nuevo
    @PostMapping
    public ResponseEntity<?> operacionGuardado(@RequestBody Usuario datos) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.guardarUsuario(datos));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // 🔹 Listar todos los usuarios
    @GetMapping
    public ResponseEntity<?> operacionBuscarTodos() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.buscarTodosLosUsuarios());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // 🔹 Buscar usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> operacionBuscarPorId(@PathVariable Integer id) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.buscarUsuarioPorId(id));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // 🔹 Buscar usuario por correo
    @GetMapping("/correo/{correo}")
    public ResponseEntity<?> operacionBuscarPorCorreo(@PathVariable String correo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.buscarUsuarioPorCorreo(correo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // 🔹 Buscar usuarios que contengan un nombre
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> operacionBuscarPorNombre(@PathVariable String nombre) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.buscarUsuariosConNombre(nombre));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // 🔹 LOGIN 🔹
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario datos) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.login(datos.getCorreo(), datos.getContraseña()));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
