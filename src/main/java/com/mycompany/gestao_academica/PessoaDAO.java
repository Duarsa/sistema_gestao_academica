/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.gestao_academica;

import java.util.List;

/**
 *
 * @author DELL
 */
public interface PessoaDAO{
    void salvar(List<Pessoa> pessoas);
    List<Pessoa> carregar();
}
