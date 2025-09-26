/*
 * Chimaltenango, 06 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Clase ArchivoUtil que permite guardar, leer y reescribir datos 
 *              en un archivo de texto llamado "datos.txt". Es utilizada para 
 *              manejar la persistencia de información dentro del proyecto.
 */

package Proyecto;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoUtil {
    private static final String FILE_NAME = "datos.txt";

    // Método para guardar una línea de texto al final del archivo
    public static void guardar(String linea) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(linea);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // Método para leer todas las líneas del archivo y devolverlas en una lista
    public static List<String> leer() {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
        return lineas;
    }

    // Método para reescribir completamente el archivo con una nueva lista de líneas
    public static void reescribirArchivo(List<String> lineas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al reescribir: " + e.getMessage());
        }
    }
}
