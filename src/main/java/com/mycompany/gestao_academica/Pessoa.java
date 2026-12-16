/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

/**
 *
 * @author DELL
 */
public abstract class Pessoa {
    private static int contador = 0;
    
    private int id;
    private String nome;
    private String cpf;
    
    //para objeto vazio
    public Pessoa(){
        this(0, "", "");
    }
    
    //contrutor para pessoa nova
    public Pessoa(String nome, String cpf){
        this(++contador, nome, cpf);
    }
    
    //construtor para salvar em lista
    public Pessoa(int id, String nome, String cpf){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        
        if(id > contador){
            contador = id;
        }
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public String getCPF(){
        return cpf;
    }
    
    public void setCPF(String cpf){
        this.cpf = cpf;
    }
    
    public int getID(){
        return id;
    }
    
    public abstract double calcularValorMensal();
    
}
