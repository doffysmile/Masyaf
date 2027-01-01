package br.com.biblioteca.connection;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionFactoryTesteManual {

    public static void main(String[] args){
        testarFalhaConexao("08S01");
    }

    public static void testarFalhaConexao(String resultEsperado) {
        try(Connection connection = ConnectionFactory.getConnection()){
            System.out.println("FAIL. Conexão estabelecida");
        }catch(SQLException e){
            String resultadoObservado = e.getSQLState();
            System.err.println("SQLState: " +  e.getSQLState());
            System.err.println("Código de erro: "+ e.getErrorCode());
            System.err.println("Tipo: "+ e.getClass().getName());

            if (resultEsperado.equals(resultadoObservado)){
                System.out.println("PASS");
            }else{
                System.out.println("FAIL. Erro fora do escopo");
            }
        }
    }
    
    public static void testarConexaoValida(){
        try(Connection connection = ConnectionFactory.getConnection()){
            System.out.println("Conexão bem sucedida");
              boolean conexaoValida = connection.isValid(5);
            if (conexaoValida){
                System.out.println("Conexão Valida, PASS");
            }else{
                System.out.println("Conexão Invalida, FAIL");
            }

        }catch (SQLException e){
            System.err.println(e.getMessage());
            System.err.println("SQLState: " +  e.getSQLState());
            System.err.println("Código de erro: "+ e.getErrorCode());
            System.err.println("Tipo: "+ e.getClass().getName());

            System.out.println("FAIL");
        }
    }

    public static void testarServidorIndsp(){
            try(Connection connection = ConnectionFactory.getConnection()){
                System.out.println("FAIL. Conexão bem sucedida, não contribuente para esse teste");
            }catch (SQLException e){
                String resultadoEsperado = "08S01";
                String resultadoObservado = e.getSQLState();

                System.err.println("SQLState: " +  e.getSQLState());
                System.err.println("Código de erro: "+ e.getErrorCode());

                if (resultadoEsperado.equals(resultadoObservado)){
                    System.out.println("PASS");
                }else{
                    System.out.println("FAIL. Erro fora do escopo");
                }
            }
    }
}

