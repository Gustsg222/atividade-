import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Arrays;

public class SelectionSortMinimo {

   
    public static void selectionSort(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            int idxMenor = i;
            
            for (int j = i + 1; j < n; j++) {
                if (v[j] < v[idxMenor]) {
                    idxMenor = j;
                }
            }
           
            if (idxMenor != i) {
                int temp = v[i];
                v[i] = v[idxMenor];
                v[idxMenor] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Digite N (tamanho do vetor > 0): ");
            int N = scanner.nextInt();

            if (N <= 0) {
                System.out.println("❌ Erro: N deve ser maior que zero.");
                return;
            }

            int[] vetor = new int[N];
            
           
            System.out.println("Digite os " + N + " números inteiros:");
            for (int i = 0; i < N; i++) {
                vetor[i] = scanner.nextInt();
            }

            
            System.out.println("\n➡️ Antes: " + Arrays.toString(vetor));
            
           
            selectionSort(vetor);
            System.out.println("✅ Depois: " + Arrays.toString(vetor));

        } catch (InputMismatchException e) {
            System.out.println("❌ Erro de entrada: Digite apenas números inteiros.");
        } finally {
            scanner.close();
        }
    }
}