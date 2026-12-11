package com.examen.cine_fectivo.model;

import com.examen.cine_fectivo.model.enums.FormatoProyeccion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;


public final class Validaciones {

    public static final int MAX_FUNCIONES_POR_SALA = 8;

    private Validaciones() {
    }

    public static void lanzar(String error) {
        if (error != null) {
            throw new IllegalArgumentException(error);
        }
    }

    // ---------- Funcion ----------

    public static String errorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            return "El titulo de la pelicula no puede estar vacío.";
        }
        if (titulo.trim().length() > 150) {
            return "El titulo de la pelicula no puede superar los 150 caracteres.";
        }
        return null;
    }

    public static String errorDuracion(int duracion) {
        if (duracion < 60 || duracion > 240) {
            return "La duracion debe estar entre 60 y 240 minutos.";
        }
        return null;
    }

    public static String errorSala(Sala sala) {
        if (sala == null) {
            return "Debe seleccionar una sala.";
        }
        return null;
    }

    public static String errorSalaConEntradas(Sala sala, int entradasVendidas) {
        if (sala != null && entradasVendidas > sala.getCapacidad()) {
            return "No puede elegirse una sala con menor capacidad que el numero de entradas vendidas.";
        }
        return null;
    }

    public static String errorCupoSala(Sala sala) {
        if (sala != null && sala.getFunciones().size() >= MAX_FUNCIONES_POR_SALA) {
            return "La sala ya tiene el maximo de " + MAX_FUNCIONES_POR_SALA + " funciones.";
        }
        return null;
    }

    public static String errorIdioma(Idioma idioma) {
        if (idioma == null) {
            return "Debe seleccionar un idioma.";
        }
        return null;
    }

    public static String errorEntradasVendidas(int vendidas, int promocionales, Sala sala) {
        if (vendidas < 0) {
            return "El numero de entradas vendidas no puede ser negativo.";
        }
        if (sala == null) {
            return "Debe asignarse una sala antes de registrar entradas vendidas.";
        }
        if (vendidas > sala.getCapacidad()) {
            return "El numero de entradas vendidas no puede ser mayor a la capacidad de la sala.";
        }
        if (promocionales > 0 && vendidas + promocionales > sala.getCapacidad()) {
            return "Las entradas vendidas mas las promocionales no pueden superar la capacidad de la sala.";
        }
        return null;
    }

    // ---------- FuncionRegular ----------

    public static String errorEntradasPromocionales(int promocionales, int vendidas, Sala sala) {
        if (promocionales < 0 || promocionales > 5) {
            return "Las entradas promocionales no pueden ser un numero negativo o mayor a 5.";
        }
        if (sala != null && promocionales > sala.getCapacidad() - vendidas) {
            return "No hay suficientes entradas para realizar la promocion";
        }
        return null;
    }

    // ---------- FuncionPopular ----------

    public static String errorFormato(FormatoProyeccion formato) {
        if (formato == null) {
            return "Debe seleccionar un formato 2D o 3D.";
        }
        return null;
    }

    public static String errorTipoPantalla(TipoPantalla pantalla) {
        if (pantalla == null) {
            return "Debe seleccionar un tipo de pantalla.";
        }
        return null;
    }

    public static String errorPantallaCompatible(TipoPantalla pantalla, Sala sala) {
        if (sala == null) {
            return "Debe asignarse una sala antes de definir el tipo de pantalla";
        }
        if (pantalla != sala.getPantalla()) {
            return "El tipo de pantalla requerido por la funcion no es compatible con la sala";
        }
        return null;
    }

    public static String errorDiasCartelera(int dias) {
        if (dias < 14 || dias > 60) {
            return "Los dias en cartelera deben estar entre 14 y 60 dias";
        }
        return null;
    }

    // ---------- Sala ----------

    public static String errorNombreSala(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return "El nombre de la sala no puede estar vacio";
        }
        if (nombre.trim().length() > 100) {
            return "El nombre de la sala no puede superar los 100 caracteres.";
        }
        return null;
    }

    public static String errorCapacidad(int capacidad, Sala sala) {
        if (capacidad < 20 || capacidad > 250) {
            return "La capacidad de la sala debe estar entre 20 a 250 asientos.";
        }
        if (sala != null) {
            int afectadas = 0;
            for (Funcion f : sala.getFunciones()) {
                int ocupadas = sala.getCapacidad() - f.entradasRestantes();
                if (capacidad < ocupadas) {
                    afectadas++;
                }
            }
            if (afectadas > 0) {
                return "No se pudo cambiar la capacidad: " + afectadas
                        + " funcion(es) tienen mas entradas ocupadas que la nueva capacidad.";
            }
        }
        return null;
    }

    public static String errorPantallaConFunciones(TipoPantalla pantalla, Sala sala) {
        if (sala != null) {
            int afectadas = 0;
            for (Funcion f : sala.getFunciones()) {
                if (f instanceof FuncionPopular popular && popular.getTipoPantalla() != pantalla) {
                    afectadas++;
                }
            }
            if (afectadas > 0) {
                return "No se pudo cambiar la pantalla: " + afectadas
                        + " funcion(es) populares usan otro tipo de pantalla.";
            }
        }
        return null;
    }

    public static String errorTipoSala(TipoSala tipoSala) {
        if (tipoSala == null) {
            return "Debe seleccionar un tipo de sala.";
        }
        return null;
    }


}
