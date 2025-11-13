import java.util.InputMismatchException;
import java.util.Scanner;

public class FibonacciSuperMinimo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long a = 0; 
        long b = 1; 
        int n;

        try {
            System.out.print("Digite n (termos, n ≥ 1): ");
            n = scanner.nextInt();

            if (n < 1) {
                System.out.println("❌ Erro: n deve ser 1 ou maior.");
                return;
            }

            System.out.print("✅ Sequência: ");
            
            
            int contador = 0;
            while (contador < n) {
                if (contador > 0) {
                    System.out.print(", ");
                }
                
               
                System.out.print(a);
                
                
                long proximo = a + b;
                a = b;
                b = proximo;
                
                contador++;
            }
            System.out.println();

        } catch (InputMismatchException e) {
            System.out.println("❌ Erro: Entrada inválida. Digite um número inteiro.");
        } finally {
            scanner.close();
        }
    }
}