package javaApplication;

import java.util.Scanner;

public class FundamentosDeJava {
    public static void main(String[] args) {

        // Captura de datos
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuál es su Nombre Completo?\n");
        String nombre = sc.nextLine();

        System.out.print("\n¿Cuál es su Edad?\n");
        int edad = sc.nextInt();

        System.out.print("\n¿Cuál es la Calificación obtenida?\n");
        double nota = sc.nextDouble();

        // Imprime datos
        System.out.println("\n------------------------------------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nota: " + nota);

        if (nota >= 60) {
            System.out.println("¡Felicidades, ha aprobado!");
        } else {
            System.out.println("No aprobado, no te desanimes");
        }
    }
}

