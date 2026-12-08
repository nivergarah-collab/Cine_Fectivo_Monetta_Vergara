package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.model.Sala;

import java.util.List;

public class SalaDAOMySQL implements SalaDAO{
    @Override
    public List<Sala> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Sala sala) throws PersistenciaException {

    }

    @Override
    public void actualizar(Sala sala) throws PersistenciaException {

    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

    }
}
