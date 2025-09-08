package calculandomes;

import java.util.Arrays;

public class ExercOrdenacao {
    public static void executar() {
        int numeros[] = { 6, 3, 2, 7, 2, 9 };

        
        System.out.print("Array original: ");
        for (int valor : numeros) {
            System.out.print(valor + " ");
        }

        
        Arrays.sort(numeros);
        int indice = Arrays.binarySearch(numeros, 3);

   
        System.out.print("\nArray ordenado: ");
        for (int valor : numeros) {
            System.out.print(valor + " ");
        }

     
        if (indice >= 0) {
            System.out.println("\nValor encontrado: " + numeros[indice] + " no índice " + indice);
        } else {
            System.out.println("\nValor não encontrado!");
        }

     
        int preenchido[] = new int[6];
        Arrays.fill(preenchido, 9);

        System.out.print("\nArray preenchido: ");
        for (int valor : preenchido) {
            System.out.print(valor + " ");
        }
    }
}
