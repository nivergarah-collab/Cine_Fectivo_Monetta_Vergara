package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.model.Funcion;
import com.examen.cine_fectivo.model.Sala;

import java.util.List;

public interface FuncionDAO {

    List<Funcion> obtenerTodos(List<Sala> salas) throws PersistenciaException;

    void insertar(Funcion funcion) throws PersistenciaException;

    void actualizar(Funcion funcion) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}