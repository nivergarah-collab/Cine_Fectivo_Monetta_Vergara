package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.Idioma;

public abstract class Funcion {
    // aun no statics publicos

    private int id;
    // NO SE USA ACA: private int id_tipo;
    private String tituloPelicula;
    private int duracion;
    private int numeroEntradasVendidas;
    private Sala sala;
    private Idioma idioma;
    private EstadoFuncion estado;

    public Funcion(String tituloPelicula, int duracion, int numeroEntradasVendidas, Sala sala, Idioma idioma) {
        setTituloPelicula(tituloPelicula);
        setDuracion(duracion);
        validarSala(sala);
        this.sala = sala;
        setNumeroEntradasVendidas(numeroEntradasVendidas);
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

    public void setTituloPelicula(String tituloPelicula) {
        if (tituloPelicula == null || tituloPelicula.isBlank()) {
            throw new IllegalArgumentException("El titulo de la pelicula no puede estar vacío.");
        }
        if (tituloPelicula.trim().length() > 150) {
            throw new IllegalArgumentException("El titulo de la pelicula no puede superar los 150 caracteres.");
        }

        this.tituloPelicula = tituloPelicula.trim();
    }

    public void setDuracion(int duracion) {
        if (duracion < 60 || duracion > 240) {
            throw new IllegalArgumentException("La duracion debe estar entre 60 y 240 minutos.");
        }
        this.duracion = duracion;
    }

    public void setNumeroEntradasVendidas(int numeroEntradasVendidas) {
        if (numeroEntradasVendidas < 0) {
            throw new IllegalArgumentException("El numero de entradas vendidas no puede ser negativo.");
        }
        if (sala == null) {
            throw new IllegalArgumentException("Debe asignarse una sala antes de registrar entradas vendidas.");
        }
        if (numeroEntradasVendidas > sala.getCapacidad()) {
            throw new IllegalArgumentException("El numero de entradas vendidas no puede ser mayor a la capacidad de la sala.");
        }
        this.numeroEntradasVendidas = numeroEntradasVendidas;
    }

    public void setSala(Sala sala) {
        validarSala(sala);
        if (this.sala == sala) {
            return;
        }
        sala.registrar(this);
        if (this.sala != null) {
            this.sala.quitarFuncion(this);
        }
        this.sala = sala;
    }

    private void validarSala(Sala sala) {
        if (sala == null) {
            throw new IllegalArgumentException("Debe seleccionar una sala.");
        }
        if (numeroEntradasVendidas > sala.getCapacidad()) {
            throw new IllegalArgumentException("No puede elegirse una sala con menor capacidad que el numero de entradas vendidas.");
        }
    }

    protected final void registrarEnSala() {
        sala.registrar(this);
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
        return this.sala.getCapacidad() - this.numeroEntradasVendidas;
    }

    public abstract int calcularValor();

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

    public String getTituloPelicula() {
        return tituloPelicula;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getNumeroEntradasVendidas() {
        return numeroEntradasVendidas;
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








    @Override
    public String toString() {
        return tituloPelicula + " (" + idioma + ") - " + sala.getNombre();
    }

    public String detalle() {
        return "Pelicula: " + tituloPelicula + "\n"
                + "Duracion: " + duracion + " min\n"
                + "Idioma: " + idioma + "\n"
                + "Sala: " + sala + "\n"
                + "Estado: " + estado + "\n"
                + "Entradas vendidas: " + numeroEntradasVendidas + "\n"
                + "Entradas restantes: " + entradasRestantes();
    }

    public abstract String resumen();



}
