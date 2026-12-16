/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

/**
 *
 * @author DELL
 */
public class Bolsista extends Aluno{
    private double descontoPercentual;
    
    //bolsista novo
    public Bolsista(String nome, String cpf, int ra, double mensalidade, double desconto)throws ValorInvalidoException{
        super(nome, cpf, ra, mensalidade);
        setDesconto(desconto);
        
    }
    
    //add bolsista na lista
    public Bolsista(int id, String nome, String cpf, int ra, double mensalidade, double desconto) throws ValorInvalidoException{
        super(id, nome, cpf, ra, mensalidade);
        setDesconto(desconto);
    }
    
    public double getDesconto(){
        
        return descontoPercentual;
    }
    
    public void setDesconto(double desconto) throws ValorInvalidoException{
        if(desconto < 0 || desconto > 100){
            throw new ValorInvalidoException("O desconto deve estar entre 0% e 100%. Valor digitado: " + desconto + "%");
        }
        this.descontoPercentual = desconto;
    }
    
    @Override
    public double calcularValorMensal(){
        double mensalidade = getMensalidade();
        return  mensalidade * (1-descontoPercentual/100);
    }
    
    @Override
    public void exibirResumo(){
        System.out.println("[BOLSISTA] ID: " + getID() 
            + " | Nome: " + getNome() 
            + " | CPF: " + getCPF() 
            + " | RA: " + getRA() 
            + " | Desconto: " + descontoPercentual + "%"
            + " | Mensalidade Final: R$ " + String.format("%.2f", calcularValorMensal()));
    
    }
    
}
