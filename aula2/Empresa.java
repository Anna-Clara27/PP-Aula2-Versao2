/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Empresa implements Autenticavel, Fornecedor, Departamento{
    
    private String razaoSocial;
    private String cnpj;
    private String ramoAtividade;
    private String emailContato;
    private String senhaAcesso;
    
    public Empresa(String razaoSocial, String cnpj, String ramoAtividade, 
                   String emailContato, String senhaAcesso) {
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.ramoAtividade = ramoAtividade;
        this.emailContato = emailContato;
        this.senhaAcesso = senhaAcesso;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRamoAtividade() {
        return ramoAtividade;
    }

    public void setRamoAtividade(String ramoAtividade) {
        this.ramoAtividade = ramoAtividade;
    }

    public String getEmailContato() {
        return emailContato;
    }

    public void setEmailContato(String emailContato) {
        this.emailContato = emailContato;
    }

    public String getSenhaAcesso() {
        return senhaAcesso;
    }

    public void setSenhaAcesso(String senhaAcesso) {
        this.senhaAcesso = senhaAcesso;
    }
    
    @Override
    public void login() {
        System.out.println("Empresa " + razaoSocial + " (CNPJ: " + cnpj + ") fazendo login");
    }
    
    @Override
    public void fornecerProduto() {
        System.out.println("Empresa " + razaoSocial + " fornecendo produtos do ramo: " + ramoAtividade);
    }
    
    @Override
    public void gerenciarDepartamento() {
        System.out.println("Empresa " + razaoSocial + " gerenciando todos os departamentos:");
        System.out.println("- Departamento de " + ramoAtividade);
        System.out.println("- Departamento Administrativo");
        System.out.println("- Departamento Financeiro");
        System.out.println("- Departamento Comercial");
    }
    
    public void exibirInformacoes() {
        System.out.println("=== INFORMACOES DA EMPRESA ===");
        System.out.println("Razao Social: " + razaoSocial);
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Ramo de Atividade: " + ramoAtividade);
        System.out.println("E-mail de Contato: " + emailContato);
    }
}