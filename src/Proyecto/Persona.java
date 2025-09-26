/*
 * Chimaltenango, 26 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Clase Persona que representa una persona con atributos básicos 
 *              como ID, nombre y edad. Proporciona métodos para acceder, modificar 
 *              y mostrar esta información.
 */

package Proyecto;

public class Persona {
    private String id;        // Identificador único de la persona
    private String nombre;    // Nombre completo de la persona
    private int edad;         // Edad de la persona

    // Constructor que inicializa los atributos principales
    public Persona(String id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getter para obtener el ID
    public String getId() {
        return id;
    }

    // Setter para actualizar el ID
    public void setId(String id) {
        this.id = id;
    }

    // Getter para obtener el nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para modificar el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para obtener la edad
    public int getEdad() {
        return edad;
    }

    // Setter para cambiar la edad
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Método para mostrar la información básica de la persona
    public void mostrarInfo() {
        System.out.println("ID: " + id + ", Nombre: " + nombre + ", Edad: " + edad);
    }
}
