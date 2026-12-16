/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class PessoaDAOarquivo implements PessoaDAO{
    private final String ARQUIVO = "academico.txt";
    
    @Override
    public void salvar(List<Pessoa> listaPessoa){
        try{
            FileWriter escrever = new FileWriter(ARQUIVO, false);
            
            for(Pessoa p: listaPessoa){
                if(p instanceof Bolsista){
                    Bolsista b = (Bolsista) p;
                    
                    escrever.write("BOLSISTA," + b.getID()+ "," + b.getNome() + "," + b.getCPF() + "," 
                                 + b.getRA() + "," + b.getMensalidade() + "," + b.getDesconto() + "\n");
                }else if(p instanceof Aluno){
                    Aluno a = (Aluno) p;
                    
                    escrever.write("ALUNO" + "," + a.getID() + "," + a.getNome() + "," + 
                            a.getCPF() + "," + a.getRA() + "," + a.getMensalidade() + "\n");
                }else if(p instanceof Professor){
                    Professor prof = (Professor) p;
                    
                    escrever.write("PROFESSOR," + prof.getID() + "," + prof.getNome() + "," + prof.getCPF() 
                            + "," + prof.getHoraTrabalhada() + "," + prof.getValorHora() 
                            + "," + prof.getMateria() + "\n");
                }
            }
            escrever.close();
            System.out.println("-> Dados salvos no " + ARQUIVO + " com sucesso!");
            
        }catch(IOException e){
            System.out.println("[X] Erro ao salvar!");
        }
        
    }
    
    @Override
    public List<Pessoa> carregar(){
        List<Pessoa> carregados =  new ArrayList<>();
        File ler = new File(ARQUIVO);
        
            
        if(!ler.exists() || ler.length()==0){
            return carregados;
        }
        
        try{
            Scanner sc = new Scanner(ler);
            
            
            while(sc.hasNextLine()){
                String linha = sc.nextLine();
                if(linha.isEmpty())continue;
                
                String[] dados = linha.split(",");
                String tipo = dados[0].trim();
                int id = Integer.parseInt(dados[1]);
                String nome = dados[2];
                String cpf = dados[3];
                
                Pessoa p = null;
                
                switch (tipo){
                    case "ALUNO":
                        int ra = Integer.parseInt(dados[4]);
                        double mensalidade = Double.parseDouble(dados[5]);
                        
                        p = new Aluno(id, nome, cpf, ra, mensalidade);
                        break;
                        
                    case "BOLSISTA":
                        int raB = Integer.parseInt(dados[4]);
                        double mensalidadeB = Double.parseDouble(dados[5]);
                        double desconto = Double.parseDouble(dados[6]);
                        
                        p = new Bolsista(id, nome, cpf, raB, mensalidadeB, desconto);
                        break;
                        
                    case "PROFESSOR":
                        int horas = Integer.parseInt(dados[4]);
                        double valor = Double.parseDouble(dados[5]);
                        String materia = dados[6];
                        
                        p = new Professor(id, nome, cpf, horas, valor, materia);
                        break;
                }
                
                if(p != null){
                    carregados.add(p);
                }
            }
            
            sc.close();
            System.out.println("Arquivo " + ARQUIVO + " carregado com sucesso! Total de " + carregados.size() + " registros.");
            
        }catch(FileNotFoundException e){
            System.out.println("[X] Falha ao carregar o arquivo!");
        }
        catch(ValorInvalidoException e){
            System.out.println("[X] Dado inválido encontrado no arquivo: " + e.getMessage());
        }
        
        return carregados;
    }

}
