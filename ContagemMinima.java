import java.util.InputMismatchException;
import java.util.Scanner;

public class ContagemMinima {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N, x, contador = 0;
        
        try {
            System.out.print("Digite N (tamanho do vetor > 0): ");
            N = scanner.nextInt();

            if (N <= 0) {
                System.out.println("❌ Erro: N deve ser maior que zero.");
                return;
            }

            int[] vetor = new int[N];
            
           
            System.out.println("Digite os " + N + " números inteiros:");
            for (int i = 0; i < N; i++) {
                vetor[i] = scanner.nextInt();
            }

            
            System.out.print("Digite o valor alvo (X): ");
            x = scanner.nextInt();

            
            for (int elemento : vetor) { 
                if (elemento == x) {
                    contador++;
                }
            }
            
            System.out.println("\n✅ O valor " + x + " ocorre " + contador + " vez(es).");

        } catch (InputMismatchException e) {
            System.out.println("❌ Erro de entrada: Digite apenas números inteiros.");
        } finally {
            scanner.close();
        }
    }
}