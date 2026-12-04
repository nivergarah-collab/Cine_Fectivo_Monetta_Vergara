package com.examen.cine_fectivo.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ExampleConexion {
    private static final String URL = "jdbc:mysql://localhost:3306/cine_efectivo";
    private static final String USUARIO = "";
    private static final String CLAVE = "";

    private ExampleConexion() {
    }

    /**
     * @return una conexión abierta a la base de datos. Quien la utiliza debe cerrarla.
     * @throws SQLException si no es posible conectarse.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    public static void main(String[] args) {
        try(Connection conexion = getConnection()) {
            System.out.println("Conectado "+ conexion.getMetaData());

        }catch (SQLException e ){
            System.out.println(e.getMessage());
        }
    }
}
