package com.example.Modulo_Familiar.ayudas;

public enum MensajeError {
    ERROR_GENERAL_FAMILIAR("Upp hemos fallado al intentar procesar el API"),
    ERROR_FAMILIAR_NO_EXISTENTE("El familiar que estas buscando no se encuentra en nuestra BD");;
    private final String descripcion;

    MensajeError(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
