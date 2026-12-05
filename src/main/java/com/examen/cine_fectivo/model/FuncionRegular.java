package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.Idioma;

public class FuncionRegular extends Funcion implements Proyectable{


    private boolean aplica_descuento;
    private boolean puede_reembolsarse;
    private int entradas_promocionales;

    public FuncionRegular(String titulo_pelicula, int duracion, int numero_entradas_vendidas, Sala sala, Idioma idioma, boolean aplica_descuento, boolean puede_reembolsarse, int entradas_promocionales) {
        super(titulo_pelicula, duracion, numero_entradas_vendidas, sala, idioma);
        setAplica_descuento(aplica_descuento);
        setPuede_reembolsarse(puede_reembolsarse);
        setEntradas_promocionales(entradas_promocionales);
    }

    //Override
    @Override
    public boolean paraProyectar() {
        return false;
    }

    @Override
    public boolean paraFinalizar() {
        return false;
    }

    @Override
    public void setNumero_entradas_vendidas(int numero_entradas_vendidas) {
        if (getSala() != null && numero_entradas_vendidas + entradas_promocionales > getSala().getCapacidad()) {
            throw new IllegalArgumentException("Las entradas vendidas mas las promocionales no pueden superar la capacidad de la sala.");
        }
        super.setNumero_entradas_vendidas(numero_entradas_vendidas);
    }

    @Override
    public void setSala(Sala sala) {
        if (sala != null && getNumero_entradas_vendidas() + entradas_promocionales > sala.getCapacidad()) {
            throw new IllegalArgumentException("La sala no tiene capacidad para las entradas vendidas y las promocionales.");
        }
        super.setSala(sala);
    }


    //setters
    public void setAplica_descuento(boolean aplica_descuento) {
        this.aplica_descuento = aplica_descuento;
    }

    public void setPuede_reembolsarse(boolean puede_reembolsarse) {
        this.puede_reembolsarse = puede_reembolsarse;
    }

    public void setEntradas_promocionales(int entradas_promocionales) {
        if (entradas_promocionales < 0 || entradas_promocionales > 5) {
            throw new IllegalArgumentException("Las entradas promocionales no pueden ser un numero negativo o mayor a 5.");
        }
        if (entradas_promocionales > super.entradasRestantes() ) {
            throw new IllegalArgumentException("No hay suficientes entradas para realizar la promocion");
        }


        this.entradas_promocionales = entradas_promocionales;
    }


    @Override
    public int entradasRestantes() {
        return super.entradasRestantes() - entradas_promocionales;
    }

    //getters
    public boolean isAplica_descuento() {
        return aplica_descuento;
    }

    public boolean isPuede_reembolsarse() {
        return puede_reembolsarse;
    }

    public int getEntradas_promocionales() {
        return entradas_promocionales;
    }
}


