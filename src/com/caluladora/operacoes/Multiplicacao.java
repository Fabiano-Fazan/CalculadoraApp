package com.caluladora.operacoes;

public class Multiplicacao implements Operacao{
    private double numero;
    private double numero2;


    @Override
    public double operacao( double numero, double numero2) {
        this.numero = numero;
        this.numero2 = numero2;
        double resultado = numero * numero2;
        System.out.println("O resultado da conta é: " + resultado);
        return resultado;
    }
}