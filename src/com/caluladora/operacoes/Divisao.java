package com.caluladora.operacoes;

public class Divisao implements Operacao {
    private double numero;
    private double numero2;


    @Override
    public double operacao(double numero, double numero2) {
        this.numero = numero;
        this.numero2 = numero2;
        double resultado = numero / numero2;
        if (numero2 != 0) {
            System.out.println("O resultado da conta é: " + resultado);
        } else
            System.out.println("Não é possível dividir por 0");

        return resultado;
    }
}

