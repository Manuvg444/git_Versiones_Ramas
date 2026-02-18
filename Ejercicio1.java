import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int entrada = sc.nextInt();
        int[] numeros = new int[entrada];

        // Pedir números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce un número entero: ");
            numeros[i] = sc.nextInt();
        }

        // Ordenar números de menor a mayor
        Arrays.sort(numeros);

        // Mostrar números ordenados
        System.out.println("\nNúmeros ordenados de menor a mayor:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }

        // Suma y media
        int suma = 0;
        for (int n : numeros)
            suma += n;
        double media = (double) suma / numeros.length;

        System.out.println("\nSuma: " + suma);
        System.out.println("Media: " + media);

        // Mayor, menor, positivos y negativos
        int mayor = numeros[0];
        int menor = numeros[0];
        int positivos = 0, negativos = 0;

        for (int n : numeros) {
            if (n > mayor)
                mayor = n;
            if (n < menor)
                menor = n;
            if (n >= 0)
                positivos++;
            else
                negativos++;
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);

        System.out.println("\nFrecuencia de cada número:");
        boolean[] contado = new boolean[numeros.length];

        for (int i = 0; i < numeros.length; i++) {
            if (!contado[i]) {
                int contador = 1;
                for (int j = i + 1; j < numeros.length; j++) {
                    if (numeros[i] == numeros[j]) {
                        contador++;
                        contado[j] = true;
                    }
                }
                System.out.println(numeros[i] + " aparece " + contador + " veces");
            }
        }

    }
}
