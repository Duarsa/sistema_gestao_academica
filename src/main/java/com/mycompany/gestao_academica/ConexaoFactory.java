/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author DELL
 */
public class ConexaoFactory {
    private static final String URL = "jdbc:sqlite:academico.db";
    
    public static Connection getConnection() throws SQLException {
    
        return DriverManager.getConnection(URL);
    }
    
    public static void inicicializarBanco(){
        String sql = """
                     CREATE TABLE IF NOT EXISTS pessoas(
                     id INTEGER PRIMARY KEY AUTOINCREMENT,
                     tipo VARCHAR(20) NOT NULL,
                     nome VARCHAR(100) NOT NULL,
                     cpf VARCHAR(14) NOT NULL UNIQUE,
                     ra INTEGER,
                     mensalidade REAL,
                     desconto REAL,
                     horas_trabalhadas INTEGER,
                     valor_hora REAL,
                     material VARCHAR(60)
                     );""";
        
        //try-with-resources - fecha automaticamente 
        try(Connection conn = getConnection();){
            //conexcão com bd
            Statement stmt = conn.createStatement();
            
            stmt.execute(sql);
            System.out.println("-> Banco de dados SQLite pronto e conectado!");
            
        }catch(SQLException e){
            System.out.println("[X] Erro ao inicializar o banco de dados: " + e.getMessage());
        }
    }
}
