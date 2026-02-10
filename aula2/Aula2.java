/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Aula2 {

    public static void main(String[] args) {

       System.out.println("=== SISTEMA DA EMPRESA ===\n");
        
        Secretario secretario = new Secretario("Carlos Silva", "111.222.333-44", 2500.00);
        Engenheiro engenheiro = new Engenheiro("Anna Almeida", "055.333.444-55", 5000.00, 1500.00);
        Diretor diretor = new Diretor("Clara Almeida", "333.444.555-66", 10000.00, "TI", "senha2703");
        Gerente gerente = new Gerente("Maria Oliveira", "444.555.666-77", 8000.00, "Comercial", "maria.oliveira");
        Cliente cliente = new Cliente("Matheus Pereira", "555.666.777-88", "matheus_pereira@gmail.com", "cliente007");
        Empresa empresa = new Empresa("Distribuidora ABC Ltda", "12.345.678/0001-99", "Tecnologia", "contato@distribuidoraabc.com.br", "empresa123");
        
        secretario.exibirInformacoes();
        secretario.calcSalario();
        System.out.println();
        
        engenheiro.exibirInformacoes();
        engenheiro.calcSalario();
        engenheiro.comissao();
        System.out.println();
        
        diretor.exibirInformacoes();
        diretor.calcSalario();
        diretor.login();
        diretor.gerenciarDepartamento();
        System.out.println();
        
        gerente.exibirInformacoes();
        gerente.calcSalario();
        gerente.login();
        gerente.gerenciarDepartamento();
        System.out.println();
        
        cliente.exibirInformacoes();
        cliente.login();
        cliente.realizarCompra();
        System.out.println();
        
        empresa.exibirInformacoes();
        empresa.login();
        empresa.fornecerProduto();
        empresa.gerenciarDepartamento();
        System.out.println();
        
        System.out.println("--- Lista de Pessoas ---");
        Pessoa[] pessoas = {secretario, engenheiro, diretor, gerente, cliente};
        for (Pessoa pessoa : pessoas) {
            pessoa.exibirInformacoes();
            System.out.println();
        }
       
        System.out.println("--- Lista de Funcionarios ---");
        Funcionario[] funcionarios = {secretario, engenheiro, diretor, gerente};
        for (Funcionario funcionario : funcionarios) {
            funcionario.calcSalario();
        }
       
        System.out.println("\n--- Sistema de Autenticacao ---");
        Autenticavel[] autenticaveis = {diretor, gerente, cliente, empresa};
        for (Autenticavel autenticavel : autenticaveis) {
            autenticavel.login();
        }
        
        System.out.println("\n--- Gestao de Departamentos ---");
        Departamento[] departamentos = {diretor, gerente, empresa};
        for (Departamento dept : departamentos) {
            dept.gerenciarDepartamento();
            System.out.println();
        }
        
        System.out.println("\n--- Fornecedores ---");
        Fornecedor fornecedor = empresa;
        fornecedor.fornecerProduto();
    }
}