import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Arrays;

public class AnaliseVetorMinima {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;
        
        try {
            System.out.print("Digite N (1-100): ");
            N = scanner.nextInt();

            
            if (N < 1 || N > 100) {
                System.out.println("❌ Erro: N deve ser 1-100.");
                return;
            }

            double[] vetor = new double[N];
            double soma = 0.0;
            
            System.out.println("Digite os " + N + " números:");

           
            for (int i = 0; i < N; i++) {
                vetor[i] = scanner.nextDouble();
            }
            
           
            double minimo = vetor[0]; 
            double maximo = vetor[0];

        
            for (double elemento : vetor) {
                soma += elemento;
                if (elemento < minimo) minimo = elemento;
                if (elemento > maximo) maximo = elemento;
            }
            
            double media = soma / N;

           
            System.out.println("\n--- Resultados ---");
            System.out.printf("Soma: %.2f\n", soma);
            System.out.printf("Média: %.2f\n", media);
            System.out.printf("Mínimo: %.2f\n", minimo);
            System.out.printf("Máximo: %.2f\n", maximo);

        } catch (InputMismatchException e) {
            System.out.println("❌ Erro de entrada: Digite apenas números válidos.");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("❌ Erro: Não foram fornecidos números suficientes.");
        } finally {
            scanner.close();
        }
    }
}