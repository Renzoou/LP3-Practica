package actividad2.vista;

import actividad2.modelo.Pedido;
import actividad2.modelo.TipoPlato;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Vista de consola de la actividad 2. */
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

    public void mostrarMenu() {
        System.out.println("""

                === RESTAURANTE ===
                1. Agregar pedido     4. Actualizar pedido
                2. Mostrar pedidos    5. Buscar pedido
                3. Eliminar pedido    6. Contar pedidos
                7. Salir""");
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

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
