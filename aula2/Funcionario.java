/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public abstract class Funcionario extends Pessoa {
    
    private double salarioBase;

    public Funcionario(String nome, String cpf, double salarioBase) {
        super(nome, cpf);
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract void calcSalario();

    public void comissao() {
        
    }
    
        @Override
    public void exibirInformacoes() {
        System.out.println("Funcionario: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Salario Base: R$ " + salarioBase);
 }
}