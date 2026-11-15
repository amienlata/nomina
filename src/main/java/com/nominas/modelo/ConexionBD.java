package com.nominas.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {

    private static final String URL = System.getProperty(
            "nomina.db.url", "jdbc:mariadb://localhost:3306/nomina");

    private static final String USUARIO = System.getProperty(
            "nomina.db.user",
            System.getenv().getOrDefault("NOMINA_DB_USER", "root"));

    private static final String PASSWORD = System.getProperty(
            "nomina.db.password",
            System.getenv().getOrDefault("NOMINA_DB_PASSWORD", "123456"));

    private ConexionBD() {
    }

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "No se encuentra el controlador JDBC de MariaDB", e);
        }

        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}

