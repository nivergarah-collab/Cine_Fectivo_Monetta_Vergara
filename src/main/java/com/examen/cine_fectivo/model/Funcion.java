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


    public Funcion() {
    }


    public Funcion(int id, String titulo_pelicula, int duracion, int numero_entradas_vendidas, Sala sala, Idioma idioma, EstadoFuncion estado) {
        this.id = id;
        this.titulo_pelicula = titulo_pelicula;
        this.duracion = duracion;
        this.numero_entradas_vendidas = numero_entradas_vendidas;
        this.sala = sala;
        this.idioma = idioma;
        this.estado = estado;
    }

    //setters

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo_pelicula(String titulo_pelicula) {
        this.titulo_pelicula = titulo_pelicula;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public void setNumero_entradas_vendidas(int numero_entradas_vendidas) {
        this.numero_entradas_vendidas = numero_entradas_vendidas;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public void setIdioma(Idioma idioma) {
        this.idioma = idioma;
    }

    public void setEstado(EstadoFuncion estado) {
        this.estado = estado;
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
