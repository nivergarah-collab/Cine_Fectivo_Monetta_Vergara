package com.examen.cine_fectivo.model.enums;

public enum Idioma {
    ESPANOL("Español"),
    SUBTITULADA("Subtitulada"),
    INGLES("Ingles");

    private final String descripcion;
    private Idioma(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        return descripcion;
    }





}
