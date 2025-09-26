/*
 * Chimaltenango, 26 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Subclase Profesor que hereda de Persona. 
 *              Contiene atributos específicos como materia y cargo. 
 *              Incluye métodos para acceder, modificar y mostrar 
 *              la información del profesor.
 */

package Proyecto;

public class Profesor extends Persona {
    private String materia;  // Materia que imparte el profesor
    private String cargo;    // Cargo o puesto que desempeña

    // Constructor que inicializa atributos heredados y propios
    public Profesor(String id, String nombre, int edad, String materia, String cargo) {
        super(id, nombre, edad);
        this.materia = materia;
        this.cargo = cargo;
    }

    // Getter para obtener la materia que enseña
    public String getMateria() {
        return materia;
    }

    // Setter para modificar la materia
    public void setMateria(String materia) {
        this.materia = materia;
    }

    // Getter para obtener el cargo
    public String getCargo() {
        return cargo;
    }

    // Setter para cambiar el cargo
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    // Método sobrescrito para mostrar la información completa del profesor
    @Override
    public void mostrarInfo() {
        System.out.println("Profesor -> ID: " + getId() + ", Nombre: " + getNombre() + 
                           ", Edad: " + getEdad() + ", Materia: " + materia + ", Cargo: " + cargo);
    }
}
