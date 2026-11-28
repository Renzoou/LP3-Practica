package actividad1;

import actividad1.controlador.PedidoControlador;
import actividad1.modelo.PedidoModelo;
import actividad1.vista.PedidoVista;

/** Crea el modelo, la vista y el controlador. */
public class Main {
    public static void main(String[] args) {
        PedidoModelo modelo = new PedidoModelo();
        PedidoVista vista = new PedidoVista();
        PedidoControlador controlador = new PedidoControlador(modelo, vista);
        controlador.iniciar();
    }
}
