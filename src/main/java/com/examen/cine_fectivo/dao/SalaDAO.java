package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.model.Sala;

import java.util.List;

public interface SalaDAO {

    List<Sala> obtenerTodos() throws PersistenciaException;

    void insertar(Sala sala) throws PersistenciaException;

    void actualizar(Sala sala) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}

