/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

/**
 *
 * @author DELL
 */
public class Aluno extends Pessoa implements Imprimivel{
    private static final double MENSALIDADE_MINIMA = 200.00;
    private int ra;
    private double valorMensalidadeBase;
    
    //aluno novo
    public Aluno(String nome, String cpf, int ra, double mensalidade)throws ValorInvalidoException{
        super(nome, cpf);
        this.ra = ra;
        setMensalidade(mensalidade);
    }
    
    //add aluno na lista
    public Aluno(int id, String nome, String cpf, int ra, double mensalidade) throws ValorInvalidoException{
        super(id, nome, cpf);
        this.ra = ra;
        setMensalidade(mensalidade);
    }
    
    public int getRA(){
        return ra;
    }
    
    public void setRA(int ra){
        this.ra = ra;
    }
    
    public double getMensalidade(){
        return valorMensalidadeBase;
    }
    
    public void setMensalidade(double mensalidade) throws ValorInvalidoException {
        if(mensalidade < MENSALIDADE_MINIMA){
            throw new ValorInvalidoException("Valor da mensalidade não deve ser inferior ao piso de " + String.format("2.f", MENSALIDADE_MINIMA));
        }
        
        this.valorMensalidadeBase = mensalidade;
    }
    
    @Override
    public double calcularValorMensal(){
        return valorMensalidadeBase;
    }
    
    @Override
    public void exibirResumo(){
        System.out.println("[ALUNO] ID: " + getID() 
            + " | Nome: " + getNome() 
            + " | CPF: " + getCPF() 
            + " | RA: " + ra 
            + " | Mensalidade: R$ " + String.format("%.2f", calcularValorMensal()));
    }
    
}
