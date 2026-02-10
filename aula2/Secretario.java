/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Secretario extends Funcionario{
    
    public Secretario(String nome, String cpf, double salarioBase) {
        super(nome, cpf, salarioBase);
    }

    @Override
    public void calcSalario() {
        double salarioTotal = getSalarioBase();
        System.out.println("Calculando salario do Secretario " + getNome() + ": R$ " + salarioTotal);
    }
    
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cargo: Secretario");
    }
}