/*
 * Chimaltenango, 06 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Clase Controlador que gestiona las operaciones del sistema escolar.
 *              Permite listar, agregar, modificar, eliminar registros y asignar 
 *              notas a los estudiantes, interactuando con la clase ArchivoUtil
 *              para la persistencia de los datos.
 */

package Proyecto;

import java.util.List;
import java.util.Scanner;

public class Controlador {
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion;
        do {
            System.out.println("\n--- Sistema Escolar ---");
            System.out.println("1. Listar registros");
            System.out.println("2. Agregar estudiante");
            System.out.println("3. Agregar profesor");
            System.out.println("4. Modificar registro");
            System.out.println("5. Eliminar registro");
            System.out.println("6. Ingresar notas de estudiante");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt(); 
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    listarRegistros();
                    break;
                case 2:
                    agregarEstudiante();
                    break;
                case 3:
                    agregarProfesor();
                    break;
                case 4:
                    modificarRegistro();
                    break;
                case 5:
                    eliminarRegistro();
                    break;
                case 6:
                    ingresarNotas();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        } while (opcion != 0);
    }

    private void listarRegistros() {
        List<String> registros = ArchivoUtil.leer();
        if (registros.isEmpty()) {
            System.out.println("No hay registros.");
        } else {
            for (String r : registros) {
                String[] datos = r.split(",");
                if (datos.length < 2) continue; // Evita errores
                if (datos[0].equalsIgnoreCase("Estudiante") && datos.length >= 14) {
                    System.out.println("Estudiante -> ID: " + datos[1] + ", Nombre: " + datos[2] +
                            ", Edad: " + datos[3] + ", Grado: " + datos[4] +
                            ", Correo: " + datos[5] + ", Zona: " + datos[6] + ", Tel: " + datos[7] +
                            ", Notas: [" + String.join(", ", datos[8], datos[9], datos[10], datos[11], datos[12], datos[13]) + "]");
                } else if (datos[0].equalsIgnoreCase("Profesor") && datos.length >= 6) {
                    System.out.println("Profesor -> ID: " + datos[1] + ", Nombre: " + datos[2] +
                            ", Edad: " + datos[3] + ", Materia: " + datos[4] + ", Cargo: " + datos[5]);
                }
            }
        }
    }

    private void agregarEstudiante() {
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Edad: "); int edad = sc.nextInt(); sc.nextLine();
        System.out.print("Grado: "); String grado = sc.nextLine();
        System.out.print("Correo: "); String correo = sc.nextLine();
        System.out.print("Zona: "); String zona = sc.nextLine();
        System.out.print("Teléfono: "); String telefono = sc.nextLine();

        // Inicializa notas en 0
        String linea = String.join(",", "Estudiante", id, nombre, String.valueOf(edad), grado, correo, zona, telefono,
                "0","0","0","0","0","0");
        ArchivoUtil.guardar(linea);
        System.out.println("Estudiante agregado.");
    }

    private void agregarProfesor() {
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Edad: "); int edad = sc.nextInt(); sc.nextLine();
        System.out.print("Materia (Matemática/Ciencias/Historia/Lenguaje/Educación Física/Inglés): "); String materia = sc.nextLine();
        System.out.print("Cargo: "); String cargo = sc.nextLine();

        String linea = String.join(",", "Profesor", id, nombre, String.valueOf(edad), materia, cargo);
        ArchivoUtil.guardar(linea);
        System.out.println("Profesor agregado.");
    }

    private void modificarRegistro() {
        List<String> registros = ArchivoUtil.leer();
        System.out.print("Ingrese ID a modificar: "); String id = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < registros.size(); i++) {
            String[] datos = registros.get(i).split(",");
            if (datos.length < 2) continue; // Evita errores
            if (datos[1].equals(id)) {
                encontrado = true;
                System.out.println("Registro encontrado: " + registros.get(i));
                System.out.print("Nuevo nombre: "); String nombre = sc.nextLine();
                System.out.print("Nueva edad: "); int edad = sc.nextInt(); sc.nextLine();

                if (datos[0].equalsIgnoreCase("Estudiante") && datos.length >= 14) {
                    System.out.print("Nuevo grado: "); String grado = sc.nextLine();
                    String[] notas = new String[]{datos[8], datos[9], datos[10], datos[11], datos[12], datos[13]};
                    registros.set(i, String.join(",", "Estudiante", id, nombre, String.valueOf(edad), grado,
                            datos[5], datos[6], datos[7], notas[0], notas[1], notas[2], notas[3], notas[4], notas[5]));
                } else if (datos[0].equalsIgnoreCase("Profesor") && datos.length >= 6) {
                    System.out.print("Nueva materia: "); String materia = sc.nextLine();
                    System.out.print("Nuevo cargo: "); String cargo = sc.nextLine();
                    registros.set(i, String.join(",", "Profesor", id, nombre, String.valueOf(edad), materia, cargo));
                }
                break;
            }
        }

        if (encontrado) {
            ArchivoUtil.reescribirArchivo(registros);
            System.out.println("Registro modificado.");
        } else {
            System.out.println("Registro no encontrado.");
        }
    }

    private void eliminarRegistro() {
        List<String> registros = ArchivoUtil.leer();
        System.out.print("Ingrese ID a eliminar: "); 
        String id = sc.nextLine();
        boolean eliminado = registros.removeIf(r -> {
            String[] datos = r.split(",");
            return datos.length > 1 && datos[1].equals(id);
        });

        if (eliminado) {
            ArchivoUtil.reescribirArchivo(registros);
            System.out.println("Registro eliminado.");
        } else {
            System.out.println("Registro no encontrado.");
        }
    }

    private void ingresarNotas() {
        List<String> registros = ArchivoUtil.leer();
        System.out.print("Ingrese ID del estudiante: ");
        String id = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < registros.size(); i++) {
            String[] datos = registros.get(i).split(",");
            if (datos.length < 14) continue; // Evita errores
            if (datos[0].equalsIgnoreCase("Estudiante") && datos[1].equals(id)) {
                encontrado = true;
                String[] materias = {"Matemática", "Ciencias", "Historia", "Lenguaje", "Educación Física", "Inglés"};
                double[] notas = new double[6];

                for (int j = 0; j < 6; j++) {
                    double nota;
                    do {
                        System.out.print("Ingrese nota de " + materias[j] + " (0-10): ");
                        nota = sc.nextDouble();
                    } while (nota < 0 || nota > 10);
                    notas[j] = nota;
                }
                sc.nextLine(); // limpiar buffer

                registros.set(i, String.join(",", "Estudiante", id, datos[2], datos[3], datos[4],
                        datos[5], datos[6], datos[7],
                        String.valueOf(notas[0]), String.valueOf(notas[1]), String.valueOf(notas[2]),
                        String.valueOf(notas[3]), String.valueOf(notas[4]), String.valueOf(notas[5])));
                break;
            }
        }

        if (encontrado) {
            ArchivoUtil.reescribirArchivo(registros);
            System.out.println("Notas actualizadas.");
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }
}
