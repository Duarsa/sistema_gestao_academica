/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_academica;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


/**
 *
 * @author DELL
 */
public class DG {
    private ArrayList<Pessoa> listaPessoa;
    private HashMap<String, Pessoa> listaPorCPF;
    private PessoaDAO dao;
    
    public DG(PessoaDAO dao){
        this.dao = dao;
       this.listaPessoa = new ArrayList<>();
       this.listaPorCPF = new HashMap<>();
    }
    
    public void addPessoa(Pessoa p)throws ValorInvalidoException{
        if(listaPorCPF.containsKey(p.getCPF())){
            throw new ValorInvalidoException("Ja existe uma pessoa cadastrada nesse CPF: " + p.getCPF());
        }
        
        listaPessoa.add(p);
        listaPorCPF.put(p.getCPF(), p);
        System.out.println("Cadastro de " + p.getNome() + " salvo com sucesso!");
    }
    
    public ArrayList<Pessoa> getLista(){
        return listaPessoa;
    }
    
    public void emitirRelatorio(){
        if(listaPessoa.isEmpty()){
            System.out.println("[X] Nenhuma pessoa cadastrada no sistema!");
            return;
        }
        
        System.out.println("\n========================================================");
        System.out.println("             RELATÓRIO DE PAGAMENTOS E MENSALIDADES       ");
        System.out.println("========================================================");
        
        for(Pessoa p: listaPessoa){
            if(p instanceof Imprimivel){
                ((Imprimivel) p).exibirResumo();
            }
        }
        
        System.out.println("========================================================\n");

    }
    
    public Pessoa buscarCPF(String cpf){
        return listaPorCPF.get(cpf.trim());
    }
    
    public void salvar(){
        dao.salvar(listaPessoa);
    }
    
    public void carregar(){
        List<Pessoa> dadosCarregados = dao.carregar();
        listaPessoa.clear();
        listaPorCPF.clear();
        
        for(Pessoa p : dadosCarregados){
            listaPessoa.add(p);
            listaPorCPF.put(p.getCPF(), p);
        }
    }
    
}
