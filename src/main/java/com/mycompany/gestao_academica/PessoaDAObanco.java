/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class PessoaDAObanco implements PessoaDAO {
    @Override
    public void salvar(List<Pessoa> pessoas){
        String sql = """
                     INSERT OR REPLACE INTO pessoas
                     (tipo, nome, cpf, ra, mensalidade, desconto, horas_trabalhadas, valor_hora, material)
                     VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)
                     """;
                    
        try(Connection conn = ConexaoFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)){
            for(Pessoa p : pessoas){
                stmt.setString(2, p.getNome());
                stmt.setString(3, p.getCPF());
                
                if(p instanceof Bolsista b){
                    stmt.setString(1, "BOLSISTA");
                    stmt.setInt(4, b.getRA());
                    stmt.setDouble(5, b.calcularValorMensal());
                    stmt.setDouble(6, b.getDesconto());
                    stmt.setNull(7, Types.INTEGER);
                    stmt.setNull(8, Types.REAL);
                    stmt.setNull(9, Types.VARCHAR);
                    
                }else if (p instanceof Aluno a){
                    stmt.setString(1, "ALUNO");
                    stmt.setInt(4, a.getRA());
                    stmt.setDouble(5, a.getMensalidade());
                    stmt.setNull(6, Types.REAL);
                    stmt.setNull(7, Types.INTEGER);
                    stmt.setNull(8, Types.REAL);
                    stmt.setNull(9, Types.VARCHAR);
                    
                }else if (p instanceof Professor prof){
                    stmt.setString(1, "PROFESSOR");
                    stmt.setNull(4, Types.INTEGER);
                    stmt.setNull(5, Types.REAL);
                    stmt.setNull(6, Types.REAL);
                    stmt.setInt(7, prof.getHoraTrabalhada());
                    stmt.setDouble(8, prof.getValorHora());
                    stmt.setString(9, prof.getMateria());
                }
                stmt.executeUpdate();
            }
            System.out.println("-> Dados salvos no Banco SQLite com sucesso!");
            
        }catch(SQLException e){
            System.out.println("[X] Erro ao salvar no banco de dados: " + e.getMessage());
        }
    }
    
    @Override
    public List<Pessoa> carregar(){
       List<Pessoa> carregados = new ArrayList<>();
       String sql = "SELECT * FROM pessoas";
       
       try(Connection conn = ConexaoFactory.getConnection();
               PreparedStatement stmt = conn.prepareStatement(sql);
               ResultSet rs = stmt.executeQuery()){
           while(rs.next()){
               String tipo = rs.getString("tipo");
               int id = rs.getInt("id");
               String nome = rs.getString("nome");
               String cpf = rs.getString("cpf");
               
               switch(tipo){
                   case "ALUNO" -> carregados.add(new Aluno(
                            id, nome, cpf,
                            rs.getInt("ra"),
                            rs.getDouble("mensalidade")
                    ));
                   case "BOLSISTA" -> carregados.add(new Bolsista(
                            id, nome, cpf,
                            rs.getInt("ra"),
                            rs.getDouble("mensalidade"),
                            rs.getDouble("desconto")
                    ));
                   case "PROFESSOR" -> carregados.add(new Professor(
                            id, nome, cpf,
                            rs.getInt("horas_trabalhadas"),
                            rs.getDouble("valor_hora"),
                            rs.getString("material")
                    ));
               }
           }
           
           System.out.println("Banco SQLite carregado com sucesso! Total de " + carregados.size() + " registros.");
       }catch(SQLException | ValorInvalidoException e){
           System.out.println("[X] Erro ao carregar do banco: " + e.getMessage());
       }
       return carregados;
    }
}
