package com.calculadora.dto;

public class UserResponse {
    private String mensagem;
    private String nome;
    private String email;

    public UserResponse(String mensagem, String nome, String email) {
        this.mensagem = mensagem;
        this.nome = nome;
        this.email = email;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
