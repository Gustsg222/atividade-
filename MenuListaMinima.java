import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuListaMinima {

    private static ArrayList<Integer> listaNumeros = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n(1) Inserir (2) Listar (3) Somar (4) Limpar (0) Sair");
            System.out.print("Opção: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> inserir();
                case 2 -> listar();
                case 3 -> somar();
                case 4 -> limpar();
                case 0 -> System.out.println("Saindo.");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next(); 
            return -1;
        }
    }

  

    public static void inserir() {
        System.out.print("Número: ");
        
        try {
            listaNumeros.add(scanner.nextInt());
        } catch (InputMismatchException e) {
            System.out.println("❌ Entrada não é número inteiro.");
            scanner.next(); 
        }
    }

    public static void listar() {
        if (listaNumeros.isEmpty()) {
            System.out.println("Lista vazia.");
            return;
        }
        System.out.println("Lista: " + listaNumeros.toString());
    }

    public static void somar() {
        long soma = 0;
        if (listaNumeros.isEmpty()) {
            System.out.println("Soma = 0 (Lista vazia).");
            return;
        }
        
        for (int num : listaNumeros) {
            soma += num;
        }
        System.out.println("Soma: " + soma);
    }

    public static void limpar() {
        listaNumeros.clear();
        System.out.println("Lista limpa.");
    }
}