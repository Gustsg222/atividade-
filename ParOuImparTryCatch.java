import java.util.InputMismatchException;
import java.util.Scanner;

public class ParOuImparTryCatch {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        
        int numero;
        
        
        boolean entradaValida = false;
        
        while (!entradaValida) {
            System.out.print("Digite um número inteiro: ");
            
            
            try {
                numero = scanner.nextInt(); 
                entradaValida = true;       
                
                
                if (numero % 2 == 0) {
                    System.out.println("Par");
                } else {
                    System.out.println("Ímpar");
                }
                
            } catch (InputMismatchException e) {
                
                System.out.println("Erro: Entrada inválida. Você deve digitar um número inteiro. Tente novamente.");
                
                
                scanner.next(); 
            }
        }
        
       
        scanner.close();
    }
}