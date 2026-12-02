package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/pagosbd";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public Connection conectar() {

        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(
                URL, USUARIO, CLAVE
            );

            System.out.println("Conexion exitosa");

        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }

        return conexion;
    }
}
    

