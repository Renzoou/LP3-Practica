package ejercicio2.vista;

import ejercicio2.modelo.Item;
import java.util.List;
import java.util.Scanner;

/** Vista del inventario. */
public class InventarioView {
    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("""

                === INVENTARIO ===
                1. Agregar objeto    4. Mostrar detalles
                2. Eliminar objeto   5. Buscar objeto
                3. Ver inventario    6. Usar objeto
                0. Salir""");
    }

    public String leer(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leer(mensaje));
            } catch (NumberFormatException e) {
                mostrarMensaje("Debe escribir un número entero.");
            }
        }
    }

    public void mostrarInventario(List<Item> items) {
        if (items.isEmpty()) {
            mostrarMensaje("El inventario está vacío.");
            return;
        }
        items.forEach(i -> System.out.println("  " + i));
    }

    public void mostrarDetallesItem(Item item) {
        System.out.println("Nombre     : " + item.getNombre());
        System.out.println("Cantidad   : " + item.getCantidad());
        System.out.println("Tipo       : " + item.getTipo());
        System.out.println("Descripción: " + item.getDescripcion());
        System.out.println("Poder      : " + item.getPoder());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
