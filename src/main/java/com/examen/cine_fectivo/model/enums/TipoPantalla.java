package com.examen.cine_fectivo.model.enums;

public enum TipoPantalla {

    NORMAL("Pantalla normal"),
    FULL("Pantalla full");

    private final String descripcion;
    private TipoPantalla(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        return descripcion;
    }
}
