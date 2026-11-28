package ejercicio1.controlador;

import ejercicio1.modelo.Producto;
import ejercicio1.modelo.TiendaModelo;
import ejercicio1.vista.TiendaVista;
import java.util.NoSuchElementException;

/** Controlador de la tienda: traduce cada opción en una operación del modelo. */
public class TiendaControlador {
    private final TiendaModelo modelo;
    private final TiendaVista vista;

    public TiendaControlador(TiendaModelo modelo, TiendaVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        try {
            while (true) {
                vista.mostrarMenu();
                String opcion = vista.leer("Opción: ");
                if (opcion.equals("0")) {
                    vista.mostrarMensaje("Gracias por su visita.");
                    return;
                }
                try {
                    ejecutar(opcion);
                } catch (IllegalArgumentException | IllegalStateException e) {
                    vista.mostrarMensaje("Aviso: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            vista.mostrarMensaje("Entrada cerrada.");
        }
    }

    private void ejecutar(String opcion) {
        switch (opcion) {
            case "1" -> {
                modelo.agregarProducto(new Producto(vista.leer("Código: "), vista.leer("Nombre: "),
                        vista.leerDecimal("Precio: "), vista.leerEntero("Stock: ")));
                vista.mostrarMensaje("Producto agregado al catálogo.");
            }
            case "2" -> vista.mostrarProductos(modelo.getProductos());
            case "3" -> {
                modelo.agregarAlCarrito(vista.leer("Código: "), vista.leerEntero("Cantidad: "));
                vista.mostrarMensaje("Agregado al carrito.");
            }
            case "4" -> vista.mostrarCarrito(modelo.getCarrito(), modelo.calcularResumen());
            case "5" -> vista.mostrarMensaje(modelo.eliminarDelCarrito(vista.leer("Código a quitar: "))
                    ? "Producto quitado del carrito." : "Ese producto no está en el carrito.");
            case "6" -> {
                modelo.aplicarCupon(vista.leer("Cupón (ESTUDIANTE o AHORRO20): "));
                vista.mostrarMensaje("Descuento aplicado.");
                vista.mostrarResumen(modelo.calcularResumen());
            }
            case "7" -> elegirEnvio();
            case "8" -> {
                vista.mostrarCompra(modelo.comprar());
                vista.mostrarMensaje("Compra realizada con éxito.");
            }
            case "9" -> vista.mostrarHistorial(modelo.getHistorial());
            default -> vista.mostrarMensaje("Opción no válida.");
        }
    }

    private void elegirEnvio() {
        TiendaModelo.Destino[] destinos = TiendaModelo.Destino.values();
        int n = vista.leerEntero("1 Recojo en tienda, 2 Arequipa, 3 Otra región: ");
        if (n < 1 || n > destinos.length) {
            throw new IllegalArgumentException("Destino no válido.");
        }
        modelo.elegirDestino(destinos[n - 1]);
        vista.mostrarMensaje("Destino: " + modelo.getDestino().getNombre());
        vista.mostrarResumen(modelo.calcularResumen());
    }
}
