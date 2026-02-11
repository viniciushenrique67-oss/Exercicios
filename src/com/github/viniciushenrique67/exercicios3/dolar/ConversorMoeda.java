package com.github.viniciushenrique67.exercicios3;

public class ConversorMoeda implements ConversaoFinaceira {

    @Override
    public void converterDolarParaReal(double valorDolar) {
        double catacaoDolar = 5.20;
        double valorReal = valorDolar * catacaoDolar;
        System.out.println("O valor em reais é: R$" + valorReal);
    }
}
