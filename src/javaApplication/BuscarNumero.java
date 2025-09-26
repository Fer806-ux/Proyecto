package javaApplication;

import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] numeros = new int[5];
            
            // Pedir al usuario que ingrese 5 números
            System.out.println("Por favor, ingresa 5 números:");
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                numeros[i] = sc.nextInt();
            }
            
            // Pedir número a buscar
            System.out.print("Ingresa el número que quieres buscar: ");
            int buscar = sc.nextInt();
            
            // Buscar el número en el arreglo
            boolean encontrado = false;
            for (int num : numeros) {
                if (num == buscar) {
                    encontrado = true;
                    break; // Si ya lo encontramos, no hace falta seguir buscando
                }
            }
            
            // Mostrar resultado
            if (encontrado) {
                System.out.println("El número " + buscar + " está en el arreglo.");
            } else {
                System.out.println("El número " + buscar + " NO está en el arreglo.");
            }
        }
    }
}
