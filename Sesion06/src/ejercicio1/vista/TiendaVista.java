package ejercicio1.vista;

import ejercicio1.modelo.Compra;
import ejercicio1.modelo.LineaCarrito;
import ejercicio1.modelo.Producto;
import ejercicio1.modelo.Resumen;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** Vista de consola de la tienda. */
public class TiendaVista {
    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("""

                === TIENDA ===
                1. Agregar producto       6. Aplicar descuento
                2. Listar productos       7. Calcular envío
                3. Agregar al carrito     8. Realizar compra
                4. Ver carrito            9. Historial de compras
                5. Eliminar del carrito   0. Salir""");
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

    public double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leer(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                mostrarMensaje("Debe escribir un número, por ejemplo 25.50");
            }
        }
    }

    public void mostrarProductos(List<Producto> productos) {
        productos.forEach(p -> System.out.println("  " + p));
    }

    public void mostrarCarrito(List<LineaCarrito> lineas, Resumen resumen) {
        if (lineas.isEmpty()) {
            mostrarMensaje("El carrito está vacío.");
            return;
        }
        mostrarLineas(lineas);
        mostrarResumen(resumen);
    }

    private void mostrarLineas(List<LineaCarrito> lineas) {
        for (LineaCarrito l : lineas) {
            System.out.printf(Locale.US, "  %-5s %-18s x%-3d S/ %8.2f%n", l.producto().getCodigo(),
                    l.producto().getNombre(), l.cantidad(), l.importe());
        }
    }

    public void mostrarResumen(Resumen r) {
        System.out.printf(Locale.US, "  Subtotal : S/ %8.2f%n  Descuento: S/ %8.2f%n", r.subtotal(), r.descuento());
        System.out.printf(Locale.US, "  Envío    : S/ %8.2f%n  TOTAL    : S/ %8.2f%n", r.envio(), r.total());
    }

    public void mostrarCompra(Compra compra) {
        System.out.println("--- Compra N° " + compra.numero() + " ---");
        mostrarLineas(compra.lineas());
        mostrarResumen(compra.resumen());
    }

    public void mostrarHistorial(List<Compra> historial) {
        if (historial.isEmpty()) {
            mostrarMensaje("Todavía no hay compras.");
            return;
        }
        historial.forEach(this::mostrarCompra);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
