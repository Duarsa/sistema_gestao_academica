/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;

/**
 *
 * @author DELL
 */
public class Professor extends Pessoa implements Imprimivel{
    private int horasTrabalhadas;
    private double valorHora;
    private String materia;
    
    public Professor(String nome, String cpf, int horas, double valor, String materia)throws ValorInvalidoException{
        super(nome, cpf);
        setHoraTrabalhada(horas);
        this.valorHora = valor;
        this.materia = materia; 
    }
    
    public Professor(int id, String nome, String cpf, int horas, double valor, String materia) throws ValorInvalidoException{
        super(id, nome, cpf);
        setHoraTrabalhada(horas);
        this.valorHora = valor;
        this.materia = materia;
    }
    
    public int getHoraTrabalhada(){
        return horasTrabalhadas;
    }
    
    public void setHoraTrabalhada(int horas)throws ValorInvalidoException{
        if(horas < 0){
            throw new ValorInvalidoException("As horas trabalhadas não deve ser inferior a 0");
        }
        this.horasTrabalhadas = horas;
    }
    
    public double getValorHora(){
        return valorHora;
    }
    
    public void setValorHora(double valor){
        this.valorHora = valor;
    }
    
    public String getMateria(){
        return materia;
    }
    
    public void setMateria(String materia){
        this.materia = materia;
    }
    
    @Override
    public double calcularValorMensal(){
        return (horasTrabalhadas * valorHora) * 30;
    }
    
    @Override
    public void exibirResumo(){
        System.out.println("[PROFESSOR] ID: " + getID() 
            + " | Nome: " + getNome() 
            + " | CPF: " + getCPF() 
            + " | Materia: " + getMateria()
            + " | Salario: R$ " + String.format("%.2f", calcularValorMensal()));
    }
}
