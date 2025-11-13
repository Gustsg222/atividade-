import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculadoraMinima {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double valor1 = 0.0;
        double valor2 = 0.0;
        String operacao;
        double resultado = 0.0;
        boolean sucesso = false;

        
        try {
            System.out.print("Digite o primeiro valor (double): ");
            valor1 = scanner.nextDouble();
            System.out.print("Digite o segundo valor (double): ");
            valor2 = scanner.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("❌ Erro de entrada: Um ou ambos os valores não são números válidos.");
            scanner.close();
            return; 
        }
        
       
        System.out.print("Digite a operação (+, -, *, /): ");
        operacao = scanner.next();
        
       
        switch (operacao) {
            case "+":
                resultado = valor1 + valor2;
                sucesso = true;
                break;
            case "-":
                resultado = valor1 - valor2;
                sucesso = true;
                break;
            case "*":
                resultado = valor1 * valor2;
                sucesso = true;
                break;
            case "/":
                if (valor2 != 0) {
                    resultado = valor1 / valor2;
                    sucesso = true;
                } else {
                    System.out.println("🛑 ERRO: Divisão por zero.");
                }
                break;
            default:
                System.out.println("❓ ERRO: Operação inválida.");
        }

        
        if (sucesso) {
            System.out.printf("\n✅ RESULTADO: %.2f %s %.2f = %.2f\n", valor1, operacao, valor2, resultado);
        }
        
        scanner.close();
    }
}