package com.examen.cine_fectivo.dao;

import com.examen.cine_fectivo.conexion.Conexion;
import com.examen.cine_fectivo.model.Funcion;
import com.examen.cine_fectivo.model.FuncionPopular;
import com.examen.cine_fectivo.model.FuncionRegular;
import com.examen.cine_fectivo.model.Sala;
import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.FormatoProyeccion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoPantalla;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FuncionDAOMySQL implements FuncionDAO {
    private static final int TIPO_REGULAR = 1;
    private static final int TIPO_POPULAR = 2;

    private static final String COLUMNAS =
            "id, id_tipo, titulo_pelicula, duracion, numero_entradas_vendidas, "
                    + "id_sala, idioma, estado, aplica_descuento, puede_reembolsarse, "
                    + "entradas_promocionales, formato, tipo_pantalla, dias_en_cartelera ";

    private static final String SQL_SELECT_VIGENTES =
            "SELECT " + COLUMNAS
                    + "FROM funcion WHERE estado <> 'FINALIZADA' ORDER BY id";

    private static final String SQL_INSERT =
            "INSERT INTO funcion (titulo_pelicula, duracion, "
                    + "numero_entradas_vendidas, id_sala, idioma, estado, "
                    + "aplica_descuento, puede_reembolsarse, entradas_promocionales, "
                    + "formato, tipo_pantalla, dias_en_cartelera, id_tipo) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE funcion SET titulo_pelicula = ?, duracion = ?, "
                    + "numero_entradas_vendidas = ?, id_sala = ?, idioma = ?, estado = ?, "
                    + "aplica_descuento = ?, puede_reembolsarse = ?, entradas_promocionales = ?, "
                    + "formato = ?, tipo_pantalla = ?, dias_en_cartelera = ? "
                    + "WHERE id = ?";

    private static final String SQL_DELETE =
            "DELETE FROM funcion WHERE id = ?";

    @Override
    public List<Funcion> obtenerTodos(List<Sala> salas) throws PersistenciaException {
        Map<Integer, Sala> salasPorId = new HashMap<>();
        for (Sala sala : salas) {
            salasPorId.put(sala.getId(), sala);
        }

        List<Funcion> funciones = new ArrayList<>();
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_SELECT_VIGENTES);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                funciones.add(crearFuncion(rs, salasPorId));
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException("No se pudieron obtener las funciones de la base de datos.", e);
        }
        return funciones;
    }

    @Override
    public void insertar(Funcion funcion) throws PersistenciaException {
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            asignarParametros(ps, funcion);
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    funcion.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo insertar la funcion " + funcion.getTituloPelicula() + ".", e);
        }
    }

    @Override
    public void actualizar(Funcion funcion) throws PersistenciaException {
        int filas;
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(SQL_UPDATE)) {
            asignarParametros(ps, funcion);
            ps.setInt(13, funcion.getId());
            filas = ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar la funcion " + funcion.getTituloPelicula() + ".", e);
        }
        if (filas == 0) {
            throw new PersistenciaException("No se pudo actualizar: no existe la funcion con id " + funcion.getId() + ".");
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
            throw new PersistenciaException("No se pudo eliminar la funcion con id " + id + ".", e);
        }
        if (filas == 0) {
            throw new PersistenciaException("No se pudo eliminar: no existe la funcion con id " + id + ".");
        }
    }

    private Funcion crearFuncion(ResultSet rs, Map<Integer, Sala> salasPorId) throws SQLException {
        Sala sala = salasPorId.get(rs.getInt("id_sala"));
        if (sala == null) {
            throw new SQLException("La funcion " + rs.getInt("id") + " apunta a una sala que no existe.");
        }

        Funcion funcion;
        if (rs.getInt("id_tipo") == TIPO_REGULAR) {
            funcion = new FuncionRegular(
                    rs.getString("titulo_pelicula"),
                    rs.getInt("duracion"),
                    rs.getInt("numero_entradas_vendidas"),
                    sala,
                    Idioma.valueOf(rs.getString("idioma")),
                    rs.getBoolean("aplica_descuento"),
                    rs.getBoolean("puede_reembolsarse"),
                    rs.getInt("entradas_promocionales"));
        } else {
            funcion = new FuncionPopular(
                    rs.getString("titulo_pelicula"),
                    rs.getInt("duracion"),
                    rs.getInt("numero_entradas_vendidas"),
                    sala,
                    Idioma.valueOf(rs.getString("idioma")),
                    formatoDesdeBD(rs.getString("formato")),
                    TipoPantalla.valueOf(rs.getString("tipo_pantalla")),
                    rs.getInt("dias_en_cartelera"));
        }
        funcion.setEstado(EstadoFuncion.valueOf(rs.getString("estado")));
        funcion.setId(rs.getInt("id"));
        return funcion;
    }

    private void asignarParametros(PreparedStatement ps, Funcion funcion) throws SQLException {
        ps.setString(1, funcion.getTituloPelicula());
        ps.setInt(2, funcion.getDuracion());
        ps.setInt(3, funcion.getNumeroEntradasVendidas());
        ps.setInt(4, funcion.getSala().getId());
        ps.setString(5, funcion.getIdioma().name());
        ps.setString(6, funcion.getEstado().name());
        if (funcion instanceof FuncionRegular regular) {
            ps.setBoolean(7, regular.isAplicaDescuento());
            ps.setBoolean(8, regular.isPuedeReembolsarse());
            ps.setInt(9, regular.getEntradasPromocionales());
            ps.setNull(10, Types.VARCHAR);
            ps.setNull(11, Types.VARCHAR);
            ps.setNull(12, Types.INTEGER);
            ps.setInt(13, TIPO_REGULAR);
        } else if (funcion instanceof FuncionPopular popular) {
            ps.setBoolean(7, false);
            ps.setBoolean(8, false);
            ps.setNull(9, Types.INTEGER);
            ps.setString(10, popular.getFormato().toString());
            ps.setString(11, popular.getTipoPantalla().name());
            ps.setInt(12, popular.getDiasEnCartelera());
            ps.setInt(13, TIPO_POPULAR);
        }
    }

    private FormatoProyeccion formatoDesdeBD(String texto) throws SQLException {
        for (FormatoProyeccion formato : FormatoProyeccion.values()) {
            if (formato.toString().equals(texto)) {
                return formato;
            }
        }
        throw new SQLException("Formato desconocido en la base de datos: " + texto);
    }
}