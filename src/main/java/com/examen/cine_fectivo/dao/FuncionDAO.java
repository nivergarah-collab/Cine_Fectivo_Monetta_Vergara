package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.model.Funcion;

import java.util.List;

public interface FuncionDAO {

    List<Funcion> obtenerTodos() throws PersistenciaException;

    void insertar(Funcion funcion) throws PersistenciaException;

    void actualizar(Funcion funcion) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}

