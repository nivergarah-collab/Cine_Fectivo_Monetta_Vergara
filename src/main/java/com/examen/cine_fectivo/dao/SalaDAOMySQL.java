package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.conexion.Conexion;
import com.examen.cine_fectivo.model.Sala;
import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SalaDAOMySQL implements SalaDAO {
    private static final String SQL_SELECT =
            "SELECT id, nombre, capacidad, pantalla, tipo_sala "
                    + "FROM sala ORDER BY id";

    private static final String SQL_INSERT =
            "INSERT INTO sala (nombre, capacidad, pantalla, tipo_sala) "
                    + "VALUES (?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE sala SET nombre = ?, capacidad = ?, pantalla = ?, tipo_sala = ? "
                    + "WHERE id = ?";

    private static final String SQL_DELETE =
            "DELETE FROM sala WHERE id = ?";

    @Override
    public List<Sala> obtenerTodos() throws PersistenciaException {
        List<Sala> salas = new ArrayList<>();
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_SELECT);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                salas.add(crearSala(rs));
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException("No se pudieron obtener las salas de la base de datos.", e);
        }
        return salas;
    }

    @Override
    public void insertar(Sala sala) throws PersistenciaException {
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            asignarParametros(ps, sala);
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    sala.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo insertar la sala " + sala.getNombre() + ".", e);
        }
    }

    @Override
    public void actualizar(Sala sala) throws PersistenciaException {
        int filas;
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_UPDATE)) {
            asignarParametros(ps, sala);
            ps.setInt(5, sala.getId());
            filas = ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar la sala " + sala.getNombre() + ".", e);
        }
        if (filas == 0) {
            throw new PersistenciaException("No se pudo actualizar: no existe la sala con id " + sala.getId() + ".");
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        int filas;
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, id);
            filas = ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar la sala con id " + id
                    + ". Si tiene funciones asociadas, elimine o reasigne esas funciones primero.", e);
        }
        if (filas == 0) {
            throw new PersistenciaException("No se pudo eliminar: no existe la sala con id " + id + ".");
        }
    }

    private Sala crearSala(ResultSet rs) throws SQLException {
        Sala sala = new Sala(
                rs.getString("nombre"),
                rs.getInt("capacidad"),
                TipoPantalla.valueOf(rs.getString("pantalla")),
                TipoSala.valueOf(rs.getString("tipo_sala")));
        sala.setId(rs.getInt("id"));
        return sala;
    }

    private void asignarParametros(PreparedStatement ps, Sala sala) throws SQLException {
        ps.setString(1, sala.getNombre());
        ps.setInt(2, sala.getCapacidad());
        ps.setString(3, sala.getPantalla().name());
        ps.setString(4, sala.getTipoSala().name());
    }
}

