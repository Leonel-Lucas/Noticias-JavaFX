package com.example.noticiasjavafx;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {
    private Connection connection = null;
    private String url = "jdbc:sqlite:src/Base Datos/Noticias.db";

    public Conexion() {
        if(connection == null) {
            try {
                Class.forName("org.sqlite.JDBC");
                connection = (Connection) DriverManager.getConnection(this.url);
            }
            catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public Connection getConnection() {
        return this.connection;
    }

    public void Close() {
        try {
            connection.close();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
