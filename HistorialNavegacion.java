import java.util.Stack;

public class HistorialNavegacion {

    public static void main(String[] args) {

        // Lista tipo Pila

        // Sistema de historial de navegación
        // Situación

        // Un navegador web necesita guardar las páginas visitadas por un usuario para permitir regresar a la página anterior usando el botón “Atrás”.

        // La estructura ideal es una Pila, porque:

        // La última página visitada
        // Es la primera que se debe mostrar al retroceder.

        Stack<String> historial = new Stack<>();

        historial.push("Google");
        historial.push("YouTube");
        historial.push("Facebook");
        historial.push("Instagram");

        System.out.println("Historial actual:");
        System.out.println(historial);

        System.out.println("\nEl usuario regresa desde: " + historial.pop());

        System.out.println("\nPágina actual:");
        System.out.println(historial.peek());

        System.out.println("\nHistorial final:");
        System.out.println(historial);
    }
}