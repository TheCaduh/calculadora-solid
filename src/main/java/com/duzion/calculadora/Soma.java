package com.duzion.calculadora;

// Classe responsavel apenas  pela soma de dois numeros
public class Soma implements Operacao {

    @Override
    public int calcular(int a, int b) {
        return a + b;
    }

}
