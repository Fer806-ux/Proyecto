/*
 * Chimaltenango, 26 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Clase Curso que representa un curso con su código y nombre. 
 *              Incluye métodos para acceder y modificar sus atributos, 
 *              además de mostrar la información del curso en consola.
 */

package Proyecto;

public class Curso {
    private String codigo;  // Código identificador del curso
    private String nombre;  // Nombre descriptivo del curso

    // Constructor que inicializa el código y nombre del curso
    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    // Getter para obtener el código del curso
    public String getCodigo() {
        return codigo;
    }

    // Setter para actualizar el código del curso
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // Getter para obtener el nombre del curso
    public String getNombre() {
        return nombre;
    }

    // Setter para actualizar el nombre del curso
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método para mostrar la información del curso en la consola
    public void mostrarInfo() {
        System.out.println("Curso -> Código: " + codigo + ", Nombre: " + nombre);
    }
}
