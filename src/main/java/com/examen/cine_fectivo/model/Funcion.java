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
        Validaciones.lanzar(Validaciones.errorTitulo(tituloPelicula));
        this.tituloPelicula = tituloPelicula.trim();
    }

    public void setDuracion(int duracion) {
        Validaciones.lanzar(Validaciones.errorDuracion(duracion));
        this.duracion = duracion;
    }

    public void setNumeroEntradasVendidas(int numeroEntradasVendidas) {
        Validaciones.lanzar(Validaciones.errorEntradasVendidas(numeroEntradasVendidas, 0, sala));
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
        Validaciones.lanzar(Validaciones.errorSala(sala));
        Validaciones.lanzar(Validaciones.errorSalaConEntradas(sala, numeroEntradasVendidas));
    }

    protected final void registrarEnSala() {
        sala.registrar(this);
    }




    public void setIdioma(Idioma idioma) {
        Validaciones.lanzar(Validaciones.errorIdioma(idioma));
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
