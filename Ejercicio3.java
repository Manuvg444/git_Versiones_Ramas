
import java.util.Arrays;

public class Ejercicio3 {
    public static void main(String[] args) {
        int[] numeros = new int[10];

        // Generar números aleatorios
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 100) + 1;
        }

        // Mostrar array original
        System.out.println("Array generado:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }

        // Ordenar de mayor a menor
        Arrays.sort(numeros);
        int[] descendente = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            descendente[i] = numeros[numeros.length - 1 - i];
        }

        System.out.println("\nArray ordenado de mayor a menor:");
        for (int n : descendente) {
            System.out.print(n + " ");
        }

        // Mostrar solo pares
        System.out.println("\nNúmeros pares del array ordenado:");
        for (int n : descendente) {
            if (n % 2 == 0) {
                System.out.print(n + " ");
            }
        }

        int countPares = 0, countImpares = 0;

        for (int n : descendente) {
            if (n % 2 == 0)
                countPares++;
            else
                countImpares++;
        }

        int[] pares = new int[countPares];
        int[] impares = new int[countImpares];

        int ip = 0, ii = 0;
        for (int n : descendente) {
            if (n % 2 == 0)
                pares[ip++] = n;
            else
                impares[ii++] = n;
        }

        System.out.println("\nArray de pares:");
        for (int n : pares)
            System.out.print(n + " ");

        System.out.println("\nArray de impares:");
        for (int n : impares)
            System.out.print(n + " ");

    }
}
