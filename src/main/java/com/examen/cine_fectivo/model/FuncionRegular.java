package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.FormatoProyeccion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoPantalla;

public class FuncionRegular extends Funcion implements Proyectable{
    private FormatoProyeccion formato;
    private TipoPantalla tipo_pantalla;
    private int dias_en_cartelera;


    public FuncionRegular() {
    }

    public FuncionRegular(int id, String titulo_pelicula, int duracion, int numero_entradas_vendidas, Sala sala, Idioma idioma, EstadoFuncion estado, FormatoProyeccion formato, TipoPantalla tipo_pantalla, int dias_en_cartelera) {
        super(id, titulo_pelicula, duracion, numero_entradas_vendidas, sala, idioma, estado);
        this.formato = formato;
        this.tipo_pantalla = tipo_pantalla;
        this.dias_en_cartelera = dias_en_cartelera;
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


    //Setters
    public void setFormato(FormatoProyeccion formato) {
        this.formato = formato;
    }

    public void setTipo_pantalla(TipoPantalla tipo_pantalla) {
        this.tipo_pantalla = tipo_pantalla;
    }

    public void setDias_en_cartelera(int dias_en_cartelera) {
        this.dias_en_cartelera = dias_en_cartelera;
    }




























    //Getters
    public FormatoProyeccion getFormato() {
        return formato;
    }

    public TipoPantalla getTipo_pantalla() {
        return tipo_pantalla;
    }

    public int getDias_en_cartelera() {
        return dias_en_cartelera;
    }
}
