import com.caluladora.operacoes.*;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Soma soma = new Soma();
        Divisao divisao = new Divisao();
        Multiplicacao multiplicacao = new Multiplicacao();
        Subtracao subtracao = new Subtracao();


        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro valor");
        double numero = scanner.nextDouble();

        System.out.println("Digite o segundo valor");
        double numero2 = scanner.nextDouble();

        while (true) {
            System.out.println("Qual operação deseja fazer? (Use +, -, *, /) ");
            String operacao = scanner.next();

            switch (operacao) {
                case "+":
                    soma.operacao(numero, numero2);
                    break;
                case "-":
                    subtracao.operacao(numero, numero2);
                    break;
                case "*":
                    multiplicacao.operacao(numero, numero2);
                    break;
                case "/":
                    divisao.operacao(numero, numero2);
                    break;
                default:
                    System.out.println("Operação inválida.");
                    continue;
            }
            break;
        }
    }
}