package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.model.Funcion;

import java.util.List;

public class FuncionDAOMySQL implements FuncionDAO{
    @Override
    public List<Funcion> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Funcion funcion) throws PersistenciaException {

    }

    @Override
    public void actualizar(Funcion funcion) throws PersistenciaException {

    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

    }
}
