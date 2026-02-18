
import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edades = new int[5];

        // Pedir edades
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Introduce una edad: ");
            edades[i] = sc.nextInt();
        }

        // Mostrar edades
        System.out.println("\nEdades introducidas:");
        for (int e : edades) {
            System.out.print(e + " ");
        }

        // Mínima y máxima
        int min = edades[0];
        int max = edades[0];

        for (int e : edades) {
            if (e < min)
                min = e;
            if (e > max)
                max = e;
        }

        System.out.println("\nEdad mínima: " + min);
        System.out.println("Edad máxima: " + max);

        // Contar mayores y menores
        int mayores = 0, menores = 0;

        for (int e : edades) {
            if (e >= 18)
                mayores++;
            else
                menores++;
        }

        System.out.println("Mayores de edad: " + mayores);
        System.out.println("Menores de edad: " + menores);
        // Versión 5: ¿Todos mayores?
        boolean todosMayores = true;

        for (int e : edades) {
            if (e < 18) {
                todosMayores = false;
                break;
            }
        }

        System.out.println("\n¿Todos son mayores de edad? " + todosMayores);

    }
}
