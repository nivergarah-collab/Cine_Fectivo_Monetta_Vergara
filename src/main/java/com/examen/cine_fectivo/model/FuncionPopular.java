package com.examen.cine_fectivo.model;


import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.FormatoProyeccion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoPantalla;

public class FuncionPopular extends Funcion implements Proyectable {

    private static final int PRECIO_BASE = 4000;
    private static final int RECARGO_3D = 1000;
    private static final int RECARGO_PANTALLA_FULL = 1000;


    private FormatoProyeccion formato;
    private TipoPantalla tipoPantalla;
    private int diasEnCartelera;


    public FuncionPopular(String tituloPelicula, int duracion, int numeroEntradasVendidas, Sala sala, Idioma idioma, FormatoProyeccion formato, TipoPantalla tipoPantalla, int diasEnCartelera) {
        super(tituloPelicula, duracion, numeroEntradasVendidas, sala, idioma);
        setFormato(formato);
        setTipoPantalla(tipoPantalla);
        setDiasEnCartelera(diasEnCartelera);
        registrarEnSala();
    }
    //Override
    @Override
    public boolean paraProyectar() {
        return getEstado() == EstadoFuncion.PROGRAMADA;
    }

    @Override
    public boolean paraFinalizar() {
        return getEstado() == EstadoFuncion.EN_CURSO;
    }

    @Override
    public int calcularValor() {
        int valor = PRECIO_BASE;
        if (formato == FormatoProyeccion.FORMATO_3D) {
            valor += RECARGO_3D;
        }
        if (tipoPantalla == TipoPantalla.FULL) {
            valor += RECARGO_PANTALLA_FULL;
        }
        return valor;
    }



    @Override
    public void setSala(Sala sala) {
        if (sala != null && tipoPantalla != null && tipoPantalla != sala.getPantalla()) {
            throw new IllegalArgumentException("La sala seleccionada no es compatible con el tipo de pantalla de la funcion.");
        }
        super.setSala(sala);
    }

    //Setters
    public void setFormato(FormatoProyeccion formato) {
        if (formato == null) {
            throw new IllegalArgumentException("Debe seleccionar un formato 2D o 3D.");
        }
        this.formato = formato;
    }

    public void setTipoPantalla(TipoPantalla tipoPantalla) {

        if (tipoPantalla == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de pantalla.");
        }

        if (this.getSala() == null) {
            throw new IllegalArgumentException("Debe asignarse una sala antes de definir el tipo de pantalla");
        }
        if (tipoPantalla != this.getSala().getPantalla()) {
            throw new IllegalArgumentException("El tipo de pantalla requerido por la funcion no es compatible con la sala");
        }
        this.tipoPantalla = tipoPantalla;
    }

    public void setDiasEnCartelera(int diasEnCartelera) {
        if (diasEnCartelera < 14 || diasEnCartelera > 60) {
            throw new IllegalArgumentException("Los dias en cartelera deben estar entre 14 y 60 dias");
        }
        this.diasEnCartelera = diasEnCartelera;
    }

    //Getters
    public FormatoProyeccion getFormato() {
        return formato;
    }

    public TipoPantalla getTipoPantalla() {
        return tipoPantalla;
    }

    public int getDiasEnCartelera() {
        return diasEnCartelera;
    }











    @Override
    public String toString() {
        return "[Popular " + getFormato() + "] " + super.toString();
    }

    @Override
    public String detalle() {
        return super.detalle() + "\n"
                + "Tipo: Funcion popular\n"
                + "Formato: " + getFormato() + "\n"
                + "Pantalla: " + getTipoPantalla() + "\n"
                + "Dias en cartelera: " + getDiasEnCartelera();
    }

    @Override
    public String resumen() {
        StringBuilder sb = new StringBuilder("(popular) ");
        sb.append(getTituloPelicula()).append(" ");
        sb.append(formato == FormatoProyeccion.FORMATO_3D ? "3D" : "2D");
        sb.append(" (").append(getIdioma()).append(")");
        return sb.toString();
    }




}



