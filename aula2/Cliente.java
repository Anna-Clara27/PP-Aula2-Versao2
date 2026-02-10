/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula2;

/**
 *
 * @author Anna
 */
public class Cliente extends Pessoa implements Autenticavel {
    
   private String email;
    private String senha;
    
    public Cliente(String nome, String cpf, String email, String senha) {
        super(nome, cpf);
        this.email = email;
        this.senha = senha;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    @Override
    public void login() {
        System.out.println("Cliente " + getNome() + " (email: " + email + ") fazendo login");
    }
    
    public void realizarCompra() {
        System.out.println("Cliente " + getNome() + " realizando uma compra");
    }
    
    @Override
    public void exibirInformacoes() {
        System.out.println("Cliente: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Email: " + email);
    }
}