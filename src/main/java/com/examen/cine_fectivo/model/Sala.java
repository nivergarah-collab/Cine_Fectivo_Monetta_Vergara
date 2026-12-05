package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private String codigo;
    private String nombre;
    private int capacidad;
    private TipoPantalla pantalla;
    private TipoSala tipoSala;
    private List<Funcion> funciones;

    public Sala(String nombre, int capacidad, TipoPantalla pantalla, TipoSala tipoSala) {
        setNombre(nombre);
        setCapacidad(capacidad);
        setPantalla(pantalla);
        setTipoSala(tipoSala);
        this.funciones = new ArrayList<>();

    }



    //Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la sala no puede estar vacio");
        }
        this.nombre = nombre.trim();
    }

    public void setCapacidad(int capacidad) {
        if (capacidad < 60 || capacidad > 240) {
            throw new IllegalArgumentException("La capacidad de la sala debe estar entre 20 a 50 asientos.");
        }
        this.capacidad = capacidad;
    }

    public void setPantalla(TipoPantalla pantalla) {
        if (pantalla == null) {
            throw new IllegalArgumentException("Debe seleccionar un idioma.");
        }
        this.pantalla = pantalla;
    }

    public void setTipoSala(TipoSala tipoSala) {
        if (tipoSala == null) {
            throw new IllegalArgumentException("Debe seleccionar un idioma.");
        }
        this.tipoSala = tipoSala;
    }

    public void addFuncion(Funcion funcion){
        if (funciones.size() > 8 ){
            throw new IllegalArgumentException("Error al registrar. Sala con el limite de funciones asignadas");
        }
        //Revisar los validadores de las funciones si debo repetirlos o no.
        funciones.add(funcion);
        System.out.println(funcion.toString() + " registrado correctamente");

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

    public TipoSala getTipoSala() {
        return tipoSala;
    }



}
