package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.Idioma;

public class FuncionPopular extends Funcion implements Proyectable {

    private boolean aplica_descuento;
    private boolean puede_rembolsarse;
    private int entradas_promocionales;


    public FuncionPopular() {
    }

    public FuncionPopular(int id, String titulo_pelicula, int duracion, int numero_entradas_vendidas, Sala sala, Idioma idioma, EstadoFuncion estado, boolean aplica_descuento, boolean puede_rembolsarse, int entradas_promocionales) {
        super(id, titulo_pelicula, duracion, numero_entradas_vendidas, sala, idioma, estado);
        this.aplica_descuento = aplica_descuento;
        this.puede_rembolsarse = puede_rembolsarse;
        this.entradas_promocionales = entradas_promocionales;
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

    //setters
    public void setAplica_descuento(boolean aplica_descuento) {
        this.aplica_descuento = aplica_descuento;
    }

    public void setPuede_rembolsarse(boolean puede_rembolsarse) {
        this.puede_rembolsarse = puede_rembolsarse;
    }

    public void setEntradas_promocionales(int entradas_promocionales) {
        this.entradas_promocionales = entradas_promocionales;
    }








    //getters
    public boolean isAplica_descuento() {
        return aplica_descuento;
    }

    public boolean isPuede_rembolsarse() {
        return puede_rembolsarse;
    }

    public int getEntradas_promocionales() {
        return entradas_promocionales;
    }
}
