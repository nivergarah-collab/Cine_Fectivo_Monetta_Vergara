package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoSala;

public class FuncionRegular extends Funcion implements Proyectable{
    private static final int PRECIO_BASE = 3500;
    private static final int DESCUENTO_SALA_NORMAL = 1000;
    private static final int DESCUENTO_SALA_VIP = 500;

    private boolean aplicaDescuento;
    private boolean puedeReembolsarse;
    private int entradasPromocionales;

    public FuncionRegular(String tituloPelicula, int duracion, int numeroEntradasVendidas, Sala sala, Idioma idioma, boolean aplicaDescuento, boolean puedeReembolsarse, int entradasPromocionales) {
        super(tituloPelicula, duracion, numeroEntradasVendidas, sala, idioma);
        setAplicaDescuento(aplicaDescuento);
        setPuedeReembolsarse(puedeReembolsarse);
        setEntradasPromocionales(entradasPromocionales);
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
        if (aplicaDescuento) {
            valor -= (getSala().getTipoSala() == TipoSala.VIP) ? DESCUENTO_SALA_VIP : DESCUENTO_SALA_NORMAL;
        }
        return valor;
    }


    @Override
    public void setNumeroEntradasVendidas(int numeroEntradasVendidas) {
        if (getSala() != null && numeroEntradasVendidas + entradasPromocionales > getSala().getCapacidad()) {
            throw new IllegalArgumentException("Las entradas vendidas mas las promocionales no pueden superar la capacidad de la sala.");
        }
        super.setNumeroEntradasVendidas(numeroEntradasVendidas);
    }






    @Override
    public void setSala(Sala sala) {
        if (sala != null && getNumeroEntradasVendidas() + entradasPromocionales > sala.getCapacidad()) {
            throw new IllegalArgumentException("La sala no tiene capacidad para las entradas vendidas y las promocionales.");
        }
        super.setSala(sala);
    }


    //setters
    public void setAplicaDescuento(boolean aplicaDescuento) {
        this.aplicaDescuento = aplicaDescuento;
    }

    public void setPuedeReembolsarse(boolean puedeReembolsarse) {
        this.puedeReembolsarse = puedeReembolsarse;
    }

    public void setEntradasPromocionales(int entradasPromocionales) {
        if (entradasPromocionales < 0 || entradasPromocionales > 5) {
            throw new IllegalArgumentException("Las entradas promocionales no pueden ser un numero negativo o mayor a 5.");
        }
        if (entradasPromocionales > super.entradasRestantes() ) {
            throw new IllegalArgumentException("No hay suficientes entradas para realizar la promocion");
        }


        this.entradasPromocionales = entradasPromocionales;
    }


    @Override
    public int entradasRestantes() {
        return super.entradasRestantes() - entradasPromocionales;
    }

    //getters
    public boolean isAplicaDescuento() {
        return aplicaDescuento;
    }

    public boolean isPuedeReembolsarse() {
        return puedeReembolsarse;
    }

    public int getEntradasPromocionales() {
        return entradasPromocionales;
    }








    @Override
    public String toString() {
        return "[Regular] " + super.toString();
    }

    @Override
    public String detalle() {
        return super.detalle() + "\n"
                + "Tipo: Funcion regular\n"
                + "Aplica descuento: " + (isAplicaDescuento() ? "Si" : "No") + "\n"
                + "Se puede reembolsar: " + (isPuedeReembolsarse() ? "Si" : "No") + "\n"
                + "Entradas promocionales: " + getEntradasPromocionales();
    }

    @Override
    public String resumen() {
        return "(regular) " + getTituloPelicula() + " (" + getIdioma() + ")";
    }


}


