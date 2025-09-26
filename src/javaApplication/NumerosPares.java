package javaApplication;

import java.util.Scanner;

public class NumerosPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[6];

        // Pedir al usuario que ingrese 6 números
        System.out.println("Por favor, ingresa 6 números:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // Mostrar solo los números pares
        System.out.println("Los números pares que ingresaste son:");
        for (int num : numeros) {
            if (num % 2 == 0) {  // Si el número es divisible entre 2
                System.out.println(num);
            }
        }

        sc.close();
    }
}

