package com.duzion.calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        //Mostra as opcoes para o usuario
        System.out.println("Digite a operacao (+, -, *, /):");
        String operacao = teclado.nextLine();

        //Solicita os numeros
        System.out.println("Digite o primeiro numero: ");
        int a = teclado.nextInt();

        System.out.println("Digite o segundo numero: ");
        int b = teclado.nextInt();

        //Instancia a operacao correta usando SOLID
        Operacao op;

        switch (operacao) {
            case "+":
                op = new Soma();
                break;
            case "-":
                op = new Subtracao();
                break;
            case "*":
                op = new Multiplicacao();
                break;
            case "/":
                op = new Divisao();
                break;
            default:
                System.out.println("Operacao invalida!");
                teclado.close();
                return;

        }

        try {
            int resultado = calc.executarOperacao(op, a, b);
            System.out.println("Resultado: " + resultado);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getLocalizedMessage());
        }

        teclado.close();
    }
}
