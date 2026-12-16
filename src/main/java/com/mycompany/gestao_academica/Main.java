/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestao_academica;

import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Main {

    public static void main(String[] args) {
        ConexaoFactory.inicicializarBanco();
        
        Scanner sc = new Scanner(System.in);
        PessoaDAO dao = new PessoaDAObanco();
        DG gerenciar = new DG(dao);
        
        gerenciar.carregar();
        
        int op;
        
        
        
        
        
        do{
            System.out.println("\n========== SISTEMA DE GESTAO ACADEMICA ==========");
            System.out.println("1 - Cadastrar Aluno Comum");
            System.out.println("2 - Cadastrar Aluno Bolsista");
            System.out.println("3 - Cadastrar Professor");
            System.out.println("4 - Emitir Relatorio Financeiro");
            System.out.println("5 - Salvar Dados no Arquivo");
            System.out.println("6 - Buscar por CPF");
            System.out.println("9 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            op = sc.nextInt();
            sc.nextLine();
            
            switch (op){
                
                case 1:
                    System.out.println("\n--- Cadastro de Aluno Comum ---");
                    
                    System.out.print("Nome: ");
                    String nomeA = sc.nextLine();
                    
                    System.out.print("CPF (000.000.000-00): ");
                    String cpfA = sc.nextLine();
                    
                    System.out.print("RA: ");
                    int raA = sc.nextInt();
                    
                    System.out.print("Valor da mensalidade base: ");
                    double valorA = sc.nextDouble();
                    sc.nextLine();
                    
                    try{
                        Aluno aluno = new Aluno(nomeA, cpfA, raA, valorA);
                        gerenciar.addPessoa(aluno);
                        System.out.println("Aluno " + nomeA + " adicionado com sucesso!");
                        
                    }catch(ValorInvalidoException e){
                        System.out.println("\n[X] AVISO: " + e.getMessage());
                        System.out.println("O cadastro foi cancelado. Tente novamente com dados corretos.");
                    }
                    
                    break;
                    
                case 2:
                    System.out.println("\n--- Cadastro de Aluno Bolsista ---");
                    
                    System.out.print("Nome: ");
                    String nomeB = sc.nextLine();
                    
                    System.out.print("CPF (000.000.000-00): ");
                    String cpfB = sc.nextLine();
                    
                    System.out.print("RA: ");
                    int raB = sc.nextInt();
                    
                    System.out.print("Valor da Mensalidade Base: ");
                    double valorB = sc.nextDouble();
                    
                    System.out.print("Percentual de Desconto (%): ");
                    double descontoB = sc.nextDouble();
                    sc.nextLine();
                    
                    try{
                        Bolsista bolsista = new Bolsista(nomeB, cpfB, raB, valorB, descontoB);
                        gerenciar.addPessoa(bolsista);
                        System.out.println("Aluno bolsista " + nomeB + " adicionado com sucesso!");
                        
                    }catch(ValorInvalidoException e){
                        System.out.println("\n[X] AVISO: " + e.getMessage());
                        System.out.println("O cadastro foi cancelado. Tente novamente com dados corretos.");
                    }
                    
                    break;
                    
                case 3:
                    System.out.println("\n--- Cadastro de Professor ---");
                    
                    System.out.print("Nome: ");
                    String nomeP = sc.nextLine();
                    
                    System.out.print("CPF (000.000.000-00): ");
                    String cpfP = sc.nextLine();
                    
                    System.out.print("Horas Trabalhadas: ");
                    int horasP = sc.nextInt();
                    
                    System.out.print("Valor da Hora: ");
                    double valorP = sc.nextDouble();
                    sc.nextLine();
                    
                    System.out.print("Matéria: ");
                    String materiaP = sc.nextLine();
                    
                    try{
                        Professor professor = new Professor(nomeP, cpfP, horasP, valorP, materiaP);
                        gerenciar.addPessoa(professor);
                        System.out.println("Professor " + nomeP + " adicionado com sucesso!");
                        
                    }catch(ValorInvalidoException e){
                        System.out.println("\n[X] AVISO: " + e.getMessage());
                        System.out.println("O cadastro foi cancelado. Tente novamente com dados corretos.");
                    }
                    
                    break;
                    
                case 4:
                    gerenciar.emitirRelatorio();
                    break;
                    
                case 5:
                    gerenciar.salvar();
                    break;
                 
                case 6:
                    System.out.println("\n--- Buscar Cadastro por CPF ---");
                    System.out.print("Digite o CPF (000.000.000-00): ");
                    String cpf = sc.nextLine();
                    
                    Pessoa encontrada = gerenciar.buscarCPF(cpf);
                    
                    if(encontrada != null){
                        System.out.println("\n[✓] Registro encontrado!");
                        if(encontrada instanceof Imprimivel){
                            ((Imprimivel) encontrada).exibirResumo();
                        }
                    }else{
                        System.out.println("\n[X] Nenhuma pessoa encontrada com o CPF " + cpf);
                    }
                    break;
                    
                case 9:
                    System.out.println("Salvando e finalizando programa...");
                    gerenciar.salvar();
                    System.out.println("Programa finalizado com sucesso!");
                    break;
                    
                default:
                    System.out.println("[X] Opcao invalida!");
                    break;
            }
        }while(op != 9);
        
        sc.close();
    }
}
