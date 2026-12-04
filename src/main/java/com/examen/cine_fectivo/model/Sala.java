package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;

public class Sala {
    private String codigo;
    private String nombre;
    private int capacidad;
    private TipoPantalla pantalla;
    private TipoSala tipo_sala;


    public Sala() {
    }


    public Sala(String codigo, String nombre, int capacidad, TipoPantalla pantalla, TipoSala tipo_sala) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.pantalla = pantalla;
        this.tipo_sala = tipo_sala;
    }


    //Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public void setPantalla(TipoPantalla pantalla) {
        this.pantalla = pantalla;
    }

    public void setTipo_sala(TipoSala tipo_sala) {
        this.tipo_sala = tipo_sala;
    }


    //Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public TipoPantalla getPantalla() {
        return pantalla;
    }

    public TipoSala getTipo_sala() {
        return tipo_sala;
    }



}
