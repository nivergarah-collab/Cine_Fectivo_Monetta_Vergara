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

    public void agregarFuncion(Funcion funcion) {
        if (funcion == null) {
            throw new IllegalArgumentException("Debe indicar una funcion.");
        }
        if (funciones.contains(funcion)) {
            throw new IllegalArgumentException("La funcion ya esta registrada en esta sala.");
        }
        if (funciones.size() >= 8) {
            throw new IllegalArgumentException("La sala ya tiene el maximo de 8 funciones.");
        }

        Sala anterior = funcion.getSala();
        funcion.setSala(this);
        if (anterior != null && anterior != this) {
            anterior.funciones.remove(funcion);
        }
        funciones.add(funcion);
    }

    public List<Funcion> getFunciones() {
        return List.copyOf(funciones);               // para que nadie agregue por fuera y se salte las validaciones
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
