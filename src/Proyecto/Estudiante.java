/*
 * Chimaltenango, 26 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Subclase Estudiante que hereda de Persona. 
 *              Contiene información específica como grado y notas 
 *              de distintas materias. Incluye métodos para calcular 
 *              el promedio de notas y mostrar toda la información del estudiante.
 */

package Proyecto;

public class Estudiante extends Persona {
    private String grado;         // Grado académico del estudiante
    private double[] notas;       // Notas en materias: Matemática, Ciencias, Historia, Lenguaje, Educación Física, Inglés

    // Constructor que inicializa atributos heredados y específicos del estudiante
    public Estudiante(String id, String nombre, int edad, String grado, double[] notas) {
        super(id, nombre, edad);
        this.grado = grado;
        this.notas = notas;
    }

    // Getter para obtener el grado
    public String getGrado() {
        return grado;
    }

    // Setter para modificar el grado
    public void setGrado(String grado) {
        this.grado = grado;
    }

    // Getter para obtener el arreglo de notas
    public double[] getNotas() {
        return notas;
    }

    // Setter para actualizar las notas
    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    // Método para calcular el promedio de todas las notas
    public double promedio() {
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }

    // Método que sobrescribe mostrarInfo para presentar toda la información del estudiante
    @Override
    public void mostrarInfo() {
        System.out.print("Estudiante -> ID: " + getId() + ", Nombre: " + getNombre() + ", Edad: " + getEdad() + ", Grado: " + grado);
        System.out.print(", Notas [Mat, Cien, His, Leng, EduFis, Inglés]: ");
        for (double n : notas) System.out.print(n + " ");
        System.out.println(", Promedio: " + String.format("%.2f", promedio()));
    }
}
