class Caja<T> {

    // Lista tipo generico

    // Sistema de almacenamiento de productos
    // Situación

    // Una tienda necesita almacenar distintos tipos de productos usando una estructura reutilizable.

    // Se utilizarán Genéricos para permitir guardar cualquier tipo de dato sin repetir código.

    private T objeto;

    public void guardar(T objeto) {
        this.objeto = objeto;
    }

    public T obtener() {
        return objeto;
    }
}

public class SistemaProductos {

    public static void main(String[] args) {

        // Caja para texto
        Caja<String> producto1 = new Caja<>();
        producto1.guardar("Laptop");

        // Caja para números
        Caja<Integer> producto2 = new Caja<>();
        producto2.guardar(1500);

        System.out.println("Producto: " + producto1.obtener());
        System.out.println("Precio: " + producto2.obtener());
    }
}