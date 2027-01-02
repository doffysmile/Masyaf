package br.com.biblioteca.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionFactory{
    //Credenciais do Banco
    private static final String URL = System.getenv("BIBLIOTECA_DB_URL");
    private static final String USER = System.getenv("BIBLIOTECA_DB_USER");
    private static final String PASSWORD = System.getenv("BIBLIOTECA_DB_PASSWORD");

    private ConnectionFactory(){
    }
    //Método para obter a conexão com o banco de dados
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}