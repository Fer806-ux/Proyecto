/*
 * Chimaltenango, 2 de agosto 2025
 * Programador: Fernando Xicay
 * Descripción: Calculadora con métodos usando Scanner
 */

package javaApplication;

import java.util.Scanner;

public class javaApplication  {

    // Métodos para operaciones
    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static int dividir(int a, int b) {
        if (b == 0) {
            System.out.println("No se puede dividir entre cero.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULADORA ===");

        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt();

        System.out.println("Seleccione una operación:");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        int resultado = 0;

        if (opcion == 1) {
            resultado = sumar(num1, num2);
        } else if (opcion == 2) {
            resultado = restar(num1, num2);
        } else if (opcion == 3) {
            resultado = multiplicar(num1, num2);
        } else if (opcion == 4) {
            resultado = dividir(num1, num2);
        } else {
            System.out.println("Opción inválida.");
            sc.close();
            return;
        }

        System.out.println("El resultado es: " + resultado);

        sc.close();
    }
}