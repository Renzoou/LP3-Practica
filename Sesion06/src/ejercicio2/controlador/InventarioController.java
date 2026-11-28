package ejercicio2.controlador;

import ejercicio2.modelo.InventarioModel;
import ejercicio2.modelo.Item;
import ejercicio2.vista.InventarioView;
import java.util.NoSuchElementException;

/** Controlador del inventario. */
public class InventarioController {
    private final InventarioModel modelo;
    private final InventarioView vista;

    public InventarioController(InventarioModel modelo, InventarioView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        try {
            while (true) {
                vista.mostrarMenu();
                String opcion = vista.leer("Opción: ");
                switch (opcion) {
                    case "1" -> agregarItem();
                    case "2" -> eliminarItem();
                    case "3" -> verInventario();
                    case "4" -> mostrarDetalles();
                    case "5" -> buscarItem();
                    case "6" -> usarItem();
                    case "0" -> {
                        vista.mostrarMensaje("Fin del programa.");
                        return;
                    }
                    default -> vista.mostrarMensaje("Opción no válida.");
                }
            }
        } catch (NoSuchElementException e) {
            vista.mostrarMensaje("Entrada cerrada.");
        }
    }

    public void agregarItem() {
        try {
            String nombre = vista.leer("Nombre: ");
            int cantidad = vista.leerEntero("Cantidad: ");
            Item.Tipo tipo = switch (vista.leer("Tipo (1 Arma, 2 Poción): ")) {
                case "1" -> Item.Tipo.ARMA;
                case "2" -> Item.Tipo.POCION;
                default -> throw new IllegalArgumentException("Tipo no válido.");
            };
            String descripcion = vista.leer("Descripción: ");
            int poder = vista.leerEntero("Poder (daño o curación): ");
            modelo.agregarItem(new Item(nombre, cantidad, tipo, descripcion, poder));
            vista.mostrarMensaje("Objeto agregado.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Aviso: " + e.getMessage());
        }
    }

    // pide un nombre y devuelve el objeto; avisa si no existe
    private Item pedirItem() {
        Item item = modelo.buscarItem(vista.leer("Nombre del objeto: "));
        if (item == null) {
            vista.mostrarMensaje("No existe ese objeto en el inventario.");
        }
        return item;
    }

    public void eliminarItem() {
        Item item = pedirItem();
        if (item != null && modelo.eliminarItem(item)) {
            vista.mostrarMensaje("Objeto eliminado: " + item.getNombre());
        }
    }

    public void verInventario() {
        vista.mostrarInventario(modelo.obtenerItems());
    }

    public void mostrarDetalles() {
        Item item = pedirItem();
        if (item != null) {
            vista.mostrarDetallesItem(item);
        }
    }

    public void buscarItem() {
        Item item = pedirItem();
        if (item != null) {
            vista.mostrarMensaje("Encontrado: " + item);
        }
    }

    public void usarItem() {
        Item item = pedirItem();
        if (item == null) {
            return;
        }
        vista.mostrarMensaje(item.usarItem());
        if (item.getCantidad() == 0) {
            modelo.eliminarItem(item);
        }
    }
}
