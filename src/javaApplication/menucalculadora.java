package javaApplication;

import java.util.Scanner;

public class menucalculadora{

    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static float dividir(float a, float b) {
        if (b == 0) {
            System.out.println("No se puede dividir entre 0");
            return 0;
        } else {
            return a / b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("===== MENÚ CALCULADORA =====");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Ingrese el primer número: ");
                int x = sc.nextInt();
                System.out.print("Ingrese el segundo número: ");
                int y = sc.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("La suma es: " + sumar(x, y));
                        break;
                    case 2:
                        System.out.println("La resta es: " + restar(x, y));
                        break;
                    case 3:
                        System.out.println("La multiplicación es: " + multiplicar(x, y));
                        break;
                    case 4:
                        System.out.println("La división es: " + dividir(x, y));
                        break;
                }
            } else if (opcion != 5) {
                System.out.println("Opción no válida. Intente de nuevo.");
            }

            System.out.println();

        } while (opcion != 5);

        System.out.println("Gracias por usar la calculadora.");
        sc.close();
    }
}
