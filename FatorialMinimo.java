import java.util.InputMismatchException;
import java.util.Scanner;

public class FatorialMinimo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        long fatorial = 1;

        try {
            System.out.print("Digite n (0-20): ");
            n = scanner.nextInt();

            
            if (n < 0 || n > 20) {
                System.out.println("❌ Erro: O número deve estar entre 0 e 20.");
                scanner.close();
                return;
            }

            
            for (int i = 2; i <= n; i++) {
                fatorial *= i; 
            }

            System.out.println("✅ " + n + "! = " + fatorial);

        } catch (InputMismatchException e) {
            System.out.println("❌ Erro de entrada: Digite um número inteiro.");
        } finally {
            scanner.close();
        }
    }
}