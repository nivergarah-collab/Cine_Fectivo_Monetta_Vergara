package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.Idioma;

public abstract class Funcion {
    // aun no statics publicos

    private int id;
    // NO SE USA ACA: private int id_tipo;
    private String titulo_pelicula;
    private int duracion;
    private int numero_entradas_vendidas;
    private Sala sala;
    private Idioma idioma;
    private EstadoFuncion estado;

    public Funcion(String titulo_pelicula, int duracion, int numero_entradas_vendidas, Sala sala, Idioma idioma) {
        setTitulo_pelicula(titulo_pelicula);
        setDuracion(duracion);
        setSala(sala);
        setNumero_entradas_vendidas(numero_entradas_vendidas);
        setIdioma(idioma);
        this.estado = EstadoFuncion.PROGRAMADA;
    }

    //setters
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public void setTitulo_pelicula(String titulo_pelicula) {
        if (titulo_pelicula == null || titulo_pelicula.isBlank()) {
            throw new IllegalArgumentException("El titulo de la pelicula no puede estar vacío.");
        }
        this.titulo_pelicula = titulo_pelicula.trim();
    }

    public void setDuracion(int duracion) {
        if (duracion < 60 || duracion > 240) {
            throw new IllegalArgumentException("La duracion debe estar entre 60 y 240 minutos.");
        }
        this.duracion = duracion;
    }

    public void setNumero_entradas_vendidas(int numero_entradas_vendidas) {
        if (numero_entradas_vendidas < 0) {
            throw new IllegalArgumentException("El numero de entradas vendidas no puede ser negativo.");
        }
        if (sala == null) {
            throw new IllegalArgumentException("Debe asignarse una sala antes de registrar entradas vendidas.");
        }
        if (numero_entradas_vendidas > sala.getCapacidad()) {
            throw new IllegalArgumentException("El numero de entradas vendidas no puede ser mayor a la capacidad de la sala.");
        }
        this.numero_entradas_vendidas = numero_entradas_vendidas;
    }

    public void setSala(Sala sala) {
        if (sala == null) {
            throw new IllegalArgumentException("Debe seleccionar una sala.");
        }
        if (numero_entradas_vendidas > sala.getCapacidad()) {
            throw new IllegalArgumentException("No puede elegirse una sala con menor capacidad que el numero de entradas vendidas.");
        }
        this.sala = sala;
    }

    public void setIdioma(Idioma idioma) {
        if (idioma == null) {
            throw new IllegalArgumentException("Debe seleccionar un idioma.");
        }
        this.idioma = idioma;
    }

    public void setEstado(EstadoFuncion estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = estado;
    }





    //AUXILIARES
    public int entradasRestantes(){
        return this.sala.getCapacidad() - this.numero_entradas_vendidas;
    }

    public void avanzarEstado() {
        switch (estado) {
            case PROGRAMADA -> estado = EstadoFuncion.EN_CURSO;
            case EN_CURSO -> estado = EstadoFuncion.FINALIZADA;
            case FINALIZADA -> throw new IllegalArgumentException("La funcion ya finalizo; no puede avanzar de estado.");
        }



    }






























    //getters
    public int getId() {
        return id;
    }

    public String getTitulo_pelicula() {
        return titulo_pelicula;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getNumero_entradas_vendidas() {
        return numero_entradas_vendidas;
    }

    public Sala getSala() {
        return sala;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public EstadoFuncion getEstado() {
        return estado;
    }
}
