package actividad2;

import actividad2.controlador.PedidoControlador;
import actividad2.modelo.PedidoModelo;
import actividad2.vista.PedidoVista;

/** Punto de entrada de la actividad 2. */
public class Main {
    public static void main(String[] args) {
        new PedidoControlador(new PedidoModelo(), new PedidoVista()).iniciar();
    }
}
