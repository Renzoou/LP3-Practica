package ejercicio1;

import ejercicio1.controlador.TiendaControlador;
import ejercicio1.modelo.Producto;
import ejercicio1.modelo.TiendaModelo;
import ejercicio1.vista.TiendaVista;

/** Punto de entrada del carrito de compras. */
public class Main {
    public static void main(String[] args) {
        TiendaModelo modelo = new TiendaModelo();
        modelo.agregarProducto(new Producto("P01", "Teclado", 45.00, 10));
        modelo.agregarProducto(new Producto("P02", "Mouse", 25.50, 15));
        modelo.agregarProducto(new Producto("P03", "Audífonos", 89.90, 8));
        modelo.agregarProducto(new Producto("P04", "Memoria USB", 32.00, 20));
        new TiendaControlador(modelo, new TiendaVista()).iniciar();
    }
}
