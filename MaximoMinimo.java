import java.util.InputMismatchException;
import java.util.Scanner;

public class MaximoMinimo {

   
    public static int max3(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b, c;

        try {
            System.out.println("--- Encontrando o Máximo de Três ---");
            
            
            System.out.print("Digite 3 números inteiros, separados por espaço ou Enter: ");
            a = scanner.nextInt();
            b = scanner.nextInt();
            c = scanner.nextInt();
            
            
            System.out.println("\n✅ O maior valor é: " + max3(a, b, c));
            
        } catch (InputMismatchException e) {
            System.out.println("\n❌ Erro: Certifique-se de digitar **três** números inteiros válidos.");
        } finally {
            scanner.close();
        }
    }
}