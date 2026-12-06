package com.examen.cine_fectivo.model.enums;

public enum TipoSala {

    REGULAR("Sala regular", "REG"),
    VIP("Sala VIP", "VIP");

    private final String descripcion;
    private final String sigla;

    private TipoSala(String descripcion, String sigla) {
        this.descripcion = descripcion;
        this.sigla = sigla;
    }

    public String getSigla() {
        return sigla;
    }

    @Override
    public String toString() {
        return descripcion;
    }

}
