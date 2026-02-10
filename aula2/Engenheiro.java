/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Engenheiro extends Funcionario{
    
    private double comissaoTecnica;
     
    public Engenheiro(String nome, String cpf, double salarioBase, double comissaoTecnica) {
        super(nome, cpf, salarioBase);
         this.comissaoTecnica = comissaoTecnica;
    }

    public double getComissaoTecnica() {
        return comissaoTecnica;
    }

    public void setComissaoTecnica(double comissaoTecnica) {
        this.comissaoTecnica = comissaoTecnica;
    }

       @Override
    public void calcSalario() {
        double salarioTotal = getSalarioBase() + comissaoTecnica;
        System.out.println("Calculando salario da Engenheira " + getNome() + ": R$ " + salarioTotal);
    }
    
    @Override
    public void comissao() {
        System.out.println("Comissao tecnica da Engenheira " + getNome() + ": R$ " + comissaoTecnica);
    }
    
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cargo: Engenheiro");
        System.out.println("Comissao Tecnica: R$ " + comissaoTecnica);
    }
}