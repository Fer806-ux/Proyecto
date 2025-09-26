package javaApplication;

import java.util.Scanner;

public class NotasEstudiante {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        int[] notas = new int[3];
        int suma = 0;

        for (int i = 0; i < 3; i++) {
            do {
                System.out.print("Ingrese la nota " + (i + 1) + " (1 a 100): ");
                notas[i] = sc.nextInt();

                if (notas[i] < 1 || notas[i] > 100) {
                    System.out.println("Error: la nota debe estar entre 1 y 100. Intente de nuevo.");
                }
            } while (notas[i] < 1 || notas[i] > 100);

            suma += notas[i];
        }

        double promedio = suma / 3.0;

        System.out.println("\nEstudiante: " + nombre);
        System.out.println("Suma de notas: " + suma);
        System.out.printf("Promedio: %.2f\n", promedio);

        if (promedio >= 61) {
            System.out.println("¡Felicidades! Ha aprobado.");
        } else {
            System.out.println("Lo siento, ha reprobado.");
        }

        sc.close();
    }
}

