import java.util.Scanner;
import CALCULADORA.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expressao;
        System.out.println("Digite o problema: ");
        expressao = sc.nextLine();
        Calculator calculator = new Calculator(expressao);
        System.out.println(calculator.chamada(expressao));
    }
}