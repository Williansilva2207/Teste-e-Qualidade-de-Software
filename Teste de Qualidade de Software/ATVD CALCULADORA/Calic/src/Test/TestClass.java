package Test;

import CALCULADORA.Calculator;

import java.util.Scanner;

public class TestClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expressao;
        System.out.println("Digite o problema: ");
        expressao = sc.nextLine();
        Calculator calculator = new Calculator(expressao);
        System.out.println(calculator.chamada(expressao));
    }
}
