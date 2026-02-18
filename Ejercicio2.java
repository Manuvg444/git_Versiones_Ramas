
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
        // Versión 4: Rangos
        int r0_17 = 0, r18_30 = 0, r31_50 = 0, r51 = 0;

        for (int e : edades) {
            if (e <= 17)
                r0_17++;
            else if (e <= 30)
                r18_30++;
            else if (e <= 50)
                r31_50++;
            else
                r51++;
        }

        System.out.println("\nPersonas por rangos:");
        System.out.println("0-17: " + r0_17);
        System.out.println("18-30: " + r18_30);
        System.out.println("31-50: " + r31_50);
        System.out.println("51+: " + r51);

    }
}
