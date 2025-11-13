public class BuscaBinariaMinima {
    public static int buscaBinaria(int[] v, int x) {
        int ini = 0; 
        int fim = v.length - 1; 

        while (ini <= fim) {
            int meio = ini + (fim - ini) / 2; 
            
            if (v[meio] == x) return meio;
            
            if (v[meio] > x) {
                fim = meio - 1; 
            } else {
                ini = meio + 1; 
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] v = {2, 5, 8, 12, 16, 23, 38, 56};
        int x = 16;
        
        System.out.println("Vetor: " + java.util.Arrays.toString(v));
        
       
        System.out.println("Busca por " + x + ": Índice " + buscaBinaria(v, x));

        
        System.out.println("Busca por 1: Índice " + buscaBinaria(v, 1));
    }
}