import java.util.LinkedList;
import java.util.Queue;

public class TurnosBanco {

    public static void main(String[] args) {

        // Lista tipo cola

        // Sistema de turnos en un banco
        // Situación

        // Un banco necesita organizar clientes por orden de llegada.

        // La estructura ideal es una Cola, porque:

        // El primero que llega
        // Es el primero en ser atendido.

        Queue<String> clientes = new LinkedList<>();

        // Llegada de clientes
        clientes.offer("Carlos");
        clientes.offer("Ana");
        clientes.offer("Luis");
        clientes.offer("Marta");

        System.out.println("Clientes en espera:");
        System.out.println(clientes);

        // Atender cliente
        System.out.println("\nAtendiendo a: " + clientes.poll());

        System.out.println("\nSiguiente cliente:");
        System.out.println(clientes.peek());

        System.out.println("\nClientes restantes:");
        System.out.println(clientes);
    }
}