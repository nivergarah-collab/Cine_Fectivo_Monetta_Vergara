package com.examen.cine_fectivo.model.enums;

public enum FormatoProyeccion {
    FORMATO_2D("2D"),
    FORMATO_3D("3D");

    private final String descripcion;
    private FormatoProyeccion(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        return descripcion;
    }

}
