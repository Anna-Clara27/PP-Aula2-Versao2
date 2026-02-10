/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Gerente extends Funcionario implements Autenticavel, Departamento{
    
     private String nomeDepartamento;
     private String usuario;
    
    public Gerente(String nome, String cpf, double salarioBase, String nomeDepartamento, String usuario) {
        super(nome, cpf, salarioBase);
        this.nomeDepartamento = nomeDepartamento;
        this.usuario = usuario;
    }

    public String getNomeDepartamento() {
        return nomeDepartamento;
    }

    public void setNomeDepartamento(String nomeDepartamento) {
        this.nomeDepartamento = nomeDepartamento;
    }
    
     public String getUsuario() {
        return usuario;
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    @Override
    public void calcSalario() {
        double salarioTotal = getSalarioBase() * 1.3; 
        System.out.println("Calculando salario da Gerente " + getNome() + ": R$ " + salarioTotal);
    }
    
    @Override
    public void login() {
        System.out.println("Gerente " + getNome() + " (usuario: " + usuario + ") fazendo login");
    }
    
    @Override
    public void gerenciarDepartamento() {
        System.out.println("Gerente " + getNome() + " gerenciando o Departamento de " + nomeDepartamento);
    }
    
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cargo: Gerente");
        System.out.println("Departamento: " + nomeDepartamento);
        System.out.println("Usuario: " + usuario);
    }
}