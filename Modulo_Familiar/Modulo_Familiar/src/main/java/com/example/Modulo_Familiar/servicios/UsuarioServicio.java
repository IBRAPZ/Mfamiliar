package com.example.Modulo_Familiar.servicios;

import com.example.Modulo_Familiar.ayudas.EstadoUsuario;
import com.example.Modulo_Familiar.ayudas.MensajeError;
import com.example.Modulo_Familiar.modelos.Usuario;
import com.example.Modulo_Familiar.modelos.dtos.UsuarioDTO;
import com.example.Modulo_Familiar.modelos.mapas.IMapaUsuario;
import com.example.Modulo_Familiar.repositorios.IUsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicio {

    @Autowired
    private IUsuarioRepositorio repositorio;

    @Autowired
    private IMapaUsuario mapa;

    // ✅ GUARDAR USUARIO (con validación y estado por defecto)
    public UsuarioDTO guardarUsuario(Usuario datosUsuario) throws Exception {
        try {
            // 🔹 Estado por defecto si no se envía desde el frontend
            if (datosUsuario.getEstado() == null) {
                datosUsuario.setEstado(EstadoUsuario.Activo);
            }

            // 🔹 Validar si ya existe un usuario con el mismo correo
            Optional<Usuario> existente = repositorio.findByCorreo(datosUsuario.getCorreo());
            if (existente.isPresent()) {
                throw new Exception("Ya existe un usuario registrado con el correo: " + datosUsuario.getCorreo());
            }

            // 🔹 Guardar y devolver DTO
            return mapa.convertirADTO(repositorio.save(datosUsuario));

        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion() + " Detalle: " + error.getMessage());
        }
    }

    // ✅ BUSCAR TODOS LOS USUARIOS
    public List<UsuarioDTO> buscarTodosLosUsuarios() throws Exception {
        try {
            return mapa.convertirListaDTO(repositorio.findAll());
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_FAMILIAR_NO_EXISTENTE.getDescripcion() + error.getMessage());
        }
    }

    // ✅ BUSCAR USUARIO POR ID
    public UsuarioDTO buscarUsuarioPorId(Integer id) throws Exception {
        try {
            Optional<Usuario> usuario = repositorio.findById(id);
            if (usuario.isPresent()) {
                return mapa.convertirADTO(usuario.get());
            } else {
                throw new Exception(MensajeError.ERROR_FAMILIAR_NO_EXISTENTE.getDescripcion());
            }
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion() + error.getMessage());
        }
    }

    // ✅ BUSCAR USUARIO POR CORREO
    public UsuarioDTO buscarUsuarioPorCorreo(String correo) throws Exception {
        try {
            Optional<Usuario> usuario = repositorio.findByCorreo(correo);
            if (usuario.isPresent()) {
                return mapa.convertirADTO(usuario.get());
            } else {
                throw new Exception(MensajeError.ERROR_FAMILIAR_NO_EXISTENTE.getDescripcion());
            }
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion() + error.getMessage());
        }
    }

    // ✅ BUSCAR POR NOMBRE
    public List<UsuarioDTO> buscarUsuariosConNombre(String nombre) throws Exception {
        try {
            return mapa.convertirListaDTO(repositorio.findByNombreContaining(nombre));
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_GENERAL_FAMILIAR.getDescripcion() + error.getMessage());
        }
    }

    // ✅ LOGIN (correo + contraseña)
    public UsuarioDTO login(String correo, String contraseña) throws Exception {
        try {
            Optional<Usuario> usuarioEncontrado = repositorio.findByCorreo(correo);

            if (usuarioEncontrado.isEmpty()) {
                throw new Exception("Usuario no encontrado");
            }

            Usuario usuario = usuarioEncontrado.get();

            if (!usuario.getContraseña().equals(contraseña)) {
                throw new Exception("Contraseña incorrecta");
            }

            // Convertimos la entidad a DTO
            UsuarioDTO dto = mapa.convertirADTO(usuario);

            // 🔹 Si el usuario es estudiante, agregamos datos académicos simulados
            if ("Estudiante".equalsIgnoreCase(usuario.getRol().name())) {
                dto.setDocumento("1020304050");
                dto.setGrado("10°");
                dto.setPromedio(2.4);
                dto.setResumenAcademico("El estudiante presenta dificultades en matemáticas y ciencias. Requiere refuerzo semanal.");
                dto.setMaterias("[{\"materia\":\"Matemáticas\",\"nota\":2.1,\"nivel\":\"crítico\",\"recomendacion\":\"Clase de refuerzo\"}," +
                        "{\"materia\":\"Ciencias\",\"nota\":2.7,\"nivel\":\"bajo\",\"recomendacion\":\"Tutoría\"}," +
                        "{\"materia\":\"Historia\",\"nota\":3.6,\"nivel\":\"medio\"}]");
            }

            return dto;

        } catch (Exception error) {
            throw new Exception("Error al iniciar sesión: " + error.getMessage());
        }
    }
}
