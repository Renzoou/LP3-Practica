package actividad2.controlador;

import actividad2.modelo.Pedido;
import actividad2.modelo.PedidoModelo;
import actividad2.vista.PedidoVista;
import java.util.NoSuchElementException;

/** Controlador de la actividad 2. */
public class PedidoControlador {
    private final PedidoModelo modelo;
    private final PedidoVista vista;

    public PedidoControlador(PedidoModelo modelo, PedidoVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        try {
            while (true) {
                vista.mostrarMenu();
                String opcion = vista.leer("Selecciona una opción: ");
                if (opcion.equals("7")) {
                    vista.mostrarMensaje("Saliendo...");
                    return;
                }
                try {
                    ejecutar(opcion);
                } catch (IllegalArgumentException e) {
                    vista.mostrarMensaje(e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            vista.mostrarMensaje("Entrada cerrada. Saliendo...");
        }
    }

    private void ejecutar(String opcion) {
        switch (opcion) {
            case "1" -> {
                String nombre = vista.leer("Nombre del plato: ");
                Pedido p = modelo.agregar(nombre, vista.leerTipo());
                vista.mostrarMensaje("Pedido agregado: " + p);
            }
            case "2" -> vista.mostrarPedidos(modelo.getPedidos());
            case "3" -> vista.mostrarMensaje(modelo.eliminar(vista.leerEntero("Número a eliminar: "))
                    ? "Pedido eliminado." : "No existe ese pedido.");
            case "4" -> actualizar();
            case "5" -> vista.mostrarPedidos(modelo.buscar(vista.leer("Nombre o tipo a buscar: ")));
            case "6" -> vista.mostrarConteo(modelo.getPedidos().size(), modelo.contarPorTipo());
            default -> vista.mostrarMensaje("Opción no válida.");
        }
    }

    private void actualizar() {
        int numero = vista.leerEntero("Número a actualizar: ");
        if (modelo.buscarPorNumero(numero) == null) {
            vista.mostrarMensaje("No existe ese pedido.");
            return;
        }
        modelo.actualizar(numero, vista.leer("Nuevo nombre: "));
        vista.mostrarMensaje("Pedido actualizado: " + modelo.buscarPorNumero(numero));
    }
}
