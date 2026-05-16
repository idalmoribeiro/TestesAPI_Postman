package com.calculadora.dto;

public class OperationResponse {
    private String operacao;
    private double resultado;

    public OperationResponse(String operacao, double resultado) {
        this.operacao = operacao;
        this.resultado = resultado;
    }

    public String getOperacao() {
        return operacao;
    }

    public double getResultado() {
        return resultado;
    }
}
