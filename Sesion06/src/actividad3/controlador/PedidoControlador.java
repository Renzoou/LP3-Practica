package actividad3.controlador;

import actividad3.modelo.Estado;
import actividad3.modelo.Pedido;
import actividad3.modelo.PedidoModelo;
import actividad3.vista.PedidoVista;
import java.util.NoSuchElementException;

/** Controlador de la actividad 3: agrega el manejo de estados e historial. */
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
                vista.mostrarMenu(modelo.contarPendientes());
                String opcion = vista.leer("Selecciona una opción: ");
                if (opcion.equals("0")) {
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
            case "6" -> {
                vista.mostrarConteo(modelo.getPedidos().size(), modelo.contarPorTipo());
                vista.mostrarMensaje("Pedidos pendientes: " + modelo.contarPendientes());
            }
            case "7" -> vista.mostrarMensaje(modelo.completar(vista.leerEntero("Número completado: "))
                    ? "Pedido marcado como completo." : "No existe un pedido pendiente con ese número.");
            case "8" -> verPorEstado();
            case "9" -> vista.mostrarHistorial(modelo.getHistorial());
            default -> vista.mostrarMensaje("Opción no válida.");
        }
    }

    private void actualizar() {
        int numero = vista.leerEntero("Número a actualizar: ");
        Pedido p = modelo.buscarPorNumero(numero);
        if (p == null || p.getEstado() != Estado.PENDIENTE) {
            vista.mostrarMensaje("No existe un pedido pendiente con ese número.");
            return;
        }
        modelo.actualizar(numero, vista.leer("Nuevo nombre: "));
        vista.mostrarMensaje("Pedido actualizado: " + p);
    }

    private void verPorEstado() {
        String r = vista.leer("1 Pendientes, 2 Completados: ");
        switch (r) {
            case "1" -> vista.mostrarPedidos(modelo.porEstado(Estado.PENDIENTE));
            case "2" -> vista.mostrarPedidos(modelo.porEstado(Estado.COMPLETADO));
            default -> vista.mostrarMensaje("Estado no válido.");
        }
    }
}
