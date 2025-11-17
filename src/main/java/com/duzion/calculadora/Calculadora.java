package com.duzion.calculadora;

// A Calculadora agora depende  da abstracao Opercao
public class Calculadora {

    //Metodo para realizar o calculo usando operacao
    public int executarOperacao(Operacao operacao, int a, int b) {
        return operacao.calcular(a, b);
    }
}
