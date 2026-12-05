package com.examen.cine_fectivo.model;


import com.examen.cine_fectivo.model.enums.FormatoProyeccion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoPantalla;

public class FuncionPopular extends Funcion implements Proyectable {

    private FormatoProyeccion formato;
    private TipoPantalla tipo_pantalla;
    private int dias_en_cartelera;

    public FuncionPopular(String titulo_pelicula, int duracion, int numero_entradas_vendidas, Sala sala, Idioma idioma, FormatoProyeccion formato, TipoPantalla tipo_pantalla, int dias_en_cartelera) {
        super(titulo_pelicula, duracion, numero_entradas_vendidas, sala, idioma);
        setFormato(formato);
        setTipo_pantalla(tipo_pantalla);
        setDias_en_cartelera(dias_en_cartelera);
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
    public void setSala(Sala sala) {
        if (sala != null && tipo_pantalla != null && tipo_pantalla != sala.getPantalla()) {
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

    public void setTipo_pantalla(TipoPantalla tipo_pantalla) {

        if (tipo_pantalla == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de pantalla.");
        }

        if (this.getSala() == null) {
            throw new IllegalArgumentException("Debe asignarse para comparar compatibilidad de pantalla");
        }
        if (tipo_pantalla != this.getSala().getPantalla()) {
            throw new IllegalArgumentException("El tipo de pantalla requerido por la funcion no es compatible con la sala");
        }
        this.tipo_pantalla = tipo_pantalla;
    }

    public void setDias_en_cartelera(int dias_en_cartelera) {
        if (dias_en_cartelera < 14 || dias_en_cartelera > 60) {
            throw new IllegalArgumentException("Los dias en cartelera deben estar entre 14 y 60 dias");
        }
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



