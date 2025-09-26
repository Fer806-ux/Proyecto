/*
 * Chimaltenango, 26 septiembre 2025
 * Programador: Fernando Xicay Soloman
 * Descripción: Clase principal que ejecuta la aplicación. 
 *              Crea una instancia del controlador y muestra el menú principal.
 */

package Proyecto;

public class Main {
    public static void main(String[] args) {
        // Crear instancia del controlador que maneja el flujo del programa
        Controlador controlador = new Controlador();
        
        // Iniciar el menú principal de la aplicación
        controlador.menu();
    }
}
