package br.com.biblioteca;

import br.com.biblioteca.connection.ConnectionFactory;
import java.sql.Connection;
import java.sql.SQLException;

public class App{
    public static void main(String[] args){
        System.out.println("Sistema do Projeto Biblioteca Pessoal");
        
        try(Connection connection = ConnectionFactory.getConnection()){
            System.out.println("Conexão bem sucedida");
        }catch (SQLException e){
        System.err.println(e.getMessage());
        }
    }

}
