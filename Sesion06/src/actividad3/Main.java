package actividad3;

import actividad3.controlador.PedidoControlador;
import actividad3.modelo.PedidoModelo;
import actividad3.vista.PedidoVista;

/** Punto de entrada de la actividad 3. */
public class Main {
    public static void main(String[] args) {
        new PedidoControlador(new PedidoModelo(), new PedidoVista()).iniciar();
    }
}
