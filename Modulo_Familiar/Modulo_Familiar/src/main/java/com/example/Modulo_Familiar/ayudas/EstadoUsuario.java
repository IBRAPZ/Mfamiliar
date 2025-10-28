package com.example.Modulo_Familiar.ayudas;

import com.example.Modulo_Familiar.modelos.Familiar;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

public enum EstadoUsuario {
    Activo,
    Inactivo,
    Especial
}
