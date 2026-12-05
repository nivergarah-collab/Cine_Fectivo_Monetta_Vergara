package com.examen.cine_fectivo.model.enums;

public enum TipoSala {

    REGULAR("Sala regular"),
    VIP("Sala VIP");

    private final String descripcion;
    private TipoSala(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        return descripcion;
    }


}
