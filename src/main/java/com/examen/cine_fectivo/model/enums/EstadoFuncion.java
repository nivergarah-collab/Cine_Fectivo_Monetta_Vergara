package com.examen.cine_fectivo.model.enums;


public enum EstadoFuncion {
    PROGRAMADA("Programada"),
    EN_CURSO("En curso"),
    FINALIZADA("Finalizada");

    private final String descripcion;
    private EstadoFuncion(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        return descripcion;
    }
}
