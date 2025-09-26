package javaApplication;

import java.util.Scanner;

public class NombresInvertidos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] estudiantes = new String[5];

        // Pedir al usuario que ingrese los nombres de 5 estudiantes
        System.out.println("Por favor, ingresa los nombres de 5 estudiantes:");
        for (int i = 0; i < estudiantes.length; i++) {
            System.out.print("Nombre del estudiante " + (i + 1) + ": ");
            estudiantes[i] = sc.nextLine();
        }

        // Mostrar los nombres en orden inverso
        System.out.println("\nNombres en orden inverso:");
        for (int i = estudiantes.length - 1; i >= 0; i--) {
            System.out.println(estudiantes[i]);
        }

        sc.close();
    }
}
