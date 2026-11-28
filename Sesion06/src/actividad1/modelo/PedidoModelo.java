package actividad1.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Modelo: guarda la lista de pedidos. */
public class PedidoModelo {
    private final List<Pedido> pedidos = new ArrayList<>();

    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    /** Lista de solo lectura: los cambios se hacen únicamente desde el modelo. */
    public List<Pedido> getPedidos() {
        return Collections.unmodifiableList(pedidos);
    }
}
