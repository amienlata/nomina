package com.example.nomina.model;

import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Component
public class ConexionBD {

    private final DataSource dataSource;

    public ConexionBD(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Connection conectar() throws SQLException {
        return dataSource.getConnection();
    }
}