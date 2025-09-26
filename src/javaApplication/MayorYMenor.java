package javaApplication;

import java.util.Scanner;

public class MayorYMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        // Pedir al usuario que ingrese 5 números
        System.out.println("Por favor, ingresa 5 números:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // Inicializar mayor y menor con el primer número del arreglo
        int mayor = numeros[0];
        int menor = numeros[0];

        // Recorrer el arreglo para encontrar mayor y menor
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        // Mostrar los resultados
        System.out.println("El número mayor es: " + mayor);
        System.out.println("El número menor es: " + menor);

        sc.close();
    }
}
