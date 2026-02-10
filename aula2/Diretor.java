/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Diretor extends Funcionario implements Autenticavel, Departamento {
   
    private String nomeDepartamento;
    private String senha;
    
    public Diretor(String nome, String cpf, double salarioBase, String nomeDepartamento, String senha) {
        super(nome, cpf, salarioBase);
        this.nomeDepartamento = nomeDepartamento;
        this.senha = senha;
    }

    public String getNomeDepartamento() {
        return nomeDepartamento;
    }

    public void setNomeDepartamento(String nomeDepartamento) {
        this.nomeDepartamento = nomeDepartamento;
    }
    
     public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    @Override
    public void calcSalario() {
        double salarioTotal = getSalarioBase() * 1.5; 
        System.out.println("Calculando salario da Diretora " + getNome() + ": R$ " + salarioTotal);
    }
    
    @Override
    public void login() {
        System.out.println("Diretor " + getNome() + " fazendo login no sistema");
    }
    
     @Override
    public void gerenciarDepartamento() {
        System.out.println("Diretor " + getNome() + " gerenciando o Departamento de " + nomeDepartamento);
    }
    
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cargo: Diretora");
        System.out.println("Departamento: " + nomeDepartamento);
    }
}