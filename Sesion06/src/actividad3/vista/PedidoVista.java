package actividad3.vista;

import actividad3.modelo.Pedido;
import actividad3.modelo.TipoPlato;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Vista de consola de la actividad 3. */
public class PedidoVista {
    private final Scanner scanner = new Scanner(System.in);

    public String leer(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    /** Repite la pregunta hasta recibir un número entero. */
    public int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leer(mensaje));
            } catch (NumberFormatException e) {
                mostrarMensaje("Debe escribir un número entero.");
            }
        }
    }

    public TipoPlato leerTipo() {
        while (true) {
            int n = leerEntero("Tipo (1 Entrada, 2 Fondo, 3 Postre, 4 Bebida): ");
            if (n >= 1 && n <= TipoPlato.values().length) {
                return TipoPlato.values()[n - 1];
            }
            mostrarMensaje("Tipo no válido.");
        }
    }

    public void mostrarMenu(int pendientes) {
        System.out.println("\n=== RESTAURANTE === (pendientes: " + pendientes + ")");
        System.out.println("""
                 1. Agregar pedido      6. Contar pedidos
                 2. Mostrar pedidos     7. Marcar como completo
                 3. Eliminar pedido     8. Ver por estado
                 4. Actualizar pedido   9. Historial
                 5. Buscar pedido       0. Salir""");
    }

    public void mostrarPedidos(List<Pedido> pedidos) {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos para mostrar.");
            return;
        }
        System.out.println("Lista de pedidos:");
        pedidos.forEach(p -> System.out.println("  " + p));
    }

    public void mostrarConteo(int total, Map<TipoPlato, Integer> porTipo) {
        System.out.println("Total de pedidos: " + total);
        porTipo.forEach((tipo, cantidad) -> System.out.println("  " + tipo + ": " + cantidad));
    }

    public void mostrarHistorial(List<String> historial) {
        if (historial.isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }
        System.out.println("Historial:");
        historial.forEach(h -> System.out.println("  " + h));
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
