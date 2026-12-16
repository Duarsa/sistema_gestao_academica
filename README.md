# Sistema de Gestão Acadêmica (Java + SQLite)

Sistema desenvolvido em **Java** com foco em boas práticas de arquitetura de software, **Programação Orientada a Objetos (POO)**, princípios **SOLID**, tratamento de exceções de negócio e persistência desacoplada com **Padrão DAO** e **JDBC (SQLite)**.

---

## 🎯 Funcionalidades

- **Cadastro de Pessoas:** Suporte a três perfis distintos com regras próprias:
  - **Aluno:** RA e validação de piso mínimo de mensalidade (`R$ 200,00`).
  - **Bolsista:** Herda de Aluno e aplica percentual de desconto validado (`0%` a `100%`).
  - **Professor:** Controle de matéria, valor-hora validado (`> 0`) e horas trabalhadas (com suporte a saldo negativo/banco de horas).
- **Prevenção de Duplicidade e Busca Rápida:** Índice em memória via `HashMap<String, Pessoa>` garantindo unicidade por CPF e consulta instantânea $O(1)$.
- **Relatório Financeiro:** Emissão polimórfica de resumos de mensalidades e pagamentos via interface `Imprimivel`.
- **Persistência Flexível:** Suporte tanto a armazenamento em arquivo texto (`.txt`) quanto em banco de dados relacional (**SQLite**), alternáveis em uma única linha no `Main`.

---

## 🏗️ Arquitetura e Conceitos Aplicados

O projeto foi estruturado para desacoplar completamente as regras de negócio da camada de armazenamento de dados:

```text
[Main] ──► [DG (Regras & HashMap)] ──► [PessoaDAO (Interface)]
                                                ▲
                         ┌──────────────────────┴──────────────────────┐
                         │                                             │
            [PessoaDAOArquivo (.txt)]                    [PessoaDAOBanco (SQLite/JDBC)]