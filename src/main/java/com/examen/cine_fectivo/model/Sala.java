package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private int id;
    private String nombre;
    private int capacidad;
    private TipoPantalla pantalla;
    private TipoSala tipoSala;
    private final List<Funcion> funciones = new ArrayList<>();

    public Sala(String nombre, int capacidad, TipoPantalla pantalla, TipoSala tipoSala) {
        setNombre(nombre);
        setCapacidad(capacidad);
        setPantalla(pantalla);
        setTipoSala(tipoSala);
    }



    //Setters
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la sala no puede estar vacio");
        }
        if (nombre.trim().length() > 100) {
            throw new IllegalArgumentException("El nombre de la sala no puede superar los 100 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public void setCapacidad(int capacidad) {
        if (capacidad < 20 || capacidad > 250) {
            throw new IllegalArgumentException("La capacidad de la sala debe estar entre 20 a 250 asientos.");
        }
        int afectadas = 0;
        for (Funcion f: funciones){
            int ocupadas = this.capacidad - f.entradasRestantes();
            if (capacidad < ocupadas){
                afectadas ++;
            }
        }
        if(afectadas > 0){
            throw new IllegalArgumentException("No se pudo cambiar la capacidad: "+afectadas+" funcion(es) tienen mas entradas ocupadas que la nueva capacidad." );
        }

        this.capacidad = capacidad;
    }

    public void setPantalla(TipoPantalla pantalla) {
        if (pantalla == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de pantalla.");
        }
        int afectadas = 0;
        for (Funcion f: funciones){
            if (f instanceof FuncionPopular popular){
                if (popular.getTipoPantalla() != pantalla){
                    afectadas ++;
                }
            }
        }
        if(afectadas > 0){
            throw new IllegalArgumentException("No se pudo cambiar la pantalla: " + afectadas
                    + " funcion(es) populares usan otro tipo de pantalla." );
        }




        this.pantalla = pantalla;
    }

    public void setTipoSala(TipoSala tipoSala) {
        if (tipoSala == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de sala.");
        }
        this.tipoSala = tipoSala;
    }

    public void agregarFuncion(Funcion funcion) {
        if (funcion == null) {
            throw new IllegalArgumentException("Debe indicar una funcion.");
        }
        funcion.setSala(this);
    }

    public List<Funcion> getFunciones() {
        return List.copyOf(funciones);
    }

    public String resumenFunciones() {
        if (funciones.isEmpty()) {
            return "Sin funciones";
        }
        StringBuilder sb = new StringBuilder();
        for (Funcion f : funciones) {
            sb.append(f.resumen()).append(" | \n");
        }
        return sb.toString().trim();
    }

    void registrar(Funcion funcion) {
        if (funciones.contains(funcion)) {
            throw new IllegalArgumentException("La funcion ya esta registrada en esta sala.");
        }
        if (funciones.size() >= 8) {
            throw new IllegalArgumentException("La sala ya tiene el maximo de 8 funciones.");
        }
        funciones.add(funcion);
    }

    public void quitarFuncion(Funcion funcion) {
        funciones.remove(funcion);
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getCodigo() {
        if (id == 0) {
            return "(sin guardar)";
        }
        return tipoSala.getSigla() + "-" + String.format("%03d", id);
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



    @Override
    public String toString() {
        return nombre + " (" + getCodigo() + ")";
    }

    public String detalle() {
        return getCodigo() + " - " + nombre + "\n"
                + "Capacidad: " + capacidad + " asientos\n"
                + "Pantalla: " + pantalla + "\n"
                + "Tipo de sala: " + tipoSala + "\n"
                + "Funciones: " + funciones.size() + " de 8";
    }






}
