package actividad1.controlador;

import actividad1.modelo.Pedido;
import actividad1.modelo.PedidoModelo;
import actividad1.vista.PedidoVista;
import java.util.NoSuchElementException;

/** Controlador: conecta las acciones del usuario con el modelo y la vista. */
public class PedidoControlador {
    private final PedidoModelo modelo;
    private final PedidoVista vista;

    public PedidoControlador(PedidoModelo modelo, PedidoVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void agregarPedido(String nombrePlato) {
        // isBlank rechaza también los nombres formados solo por espacios
        if (nombrePlato.isBlank()) {
            vista.mostrarMensaje("El nombre del plato no puede estar vacío.");
            return;
        }
        modelo.agregarPedido(new Pedido(nombrePlato.trim()));
        vista.mostrarMensaje("Pedido agregado: " + nombrePlato.trim());
    }

    public void mostrarPedidos() {
        vista.mostrarPedidos(modelo.getPedidos());
    }

    public void iniciar() {
        try {
            String opcion;
            do {
                vista.mostrarMenu();
                opcion = vista.solicitarOpcion();
                switch (opcion) {
                    case "1" -> agregarPedido(vista.solicitarNombrePlato());
                    case "2" -> mostrarPedidos();
                    case "3" -> vista.mostrarMensaje("Saliendo...");
                    default -> vista.mostrarMensaje("Opción no válida. Inténtalo de nuevo.");
                }
            } while (!opcion.equals("3"));
        } catch (NoSuchElementException e) {
            vista.mostrarMensaje("Entrada cerrada. Saliendo...");
        }
        vista.cerrarScanner();
    }
}
