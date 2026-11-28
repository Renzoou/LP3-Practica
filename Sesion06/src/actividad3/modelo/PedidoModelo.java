package actividad3.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Modelo: mantiene los pedidos activos (pendientes y completados) y un historial
 * con los pedidos que se completaron o eliminaron.
 */
public class PedidoModelo {
    private final List<Pedido> pedidos = new ArrayList<>();
    private final List<String> historial = new ArrayList<>();
    private int siguienteNumero = 1;

    public Pedido agregar(String nombre, TipoPlato tipo) {
        Pedido pedido = new Pedido(siguienteNumero, nombre, tipo);
        siguienteNumero++;
        pedidos.add(pedido);
        return pedido;
    }

    public Pedido buscarPorNumero(int numero) {
        for (Pedido p : pedidos) {
            if (p.getNumero() == numero) {
                return p;
            }
        }
        return null;
    }

    /** Quita el pedido de la lista activa y lo registra en el historial. */
    public boolean eliminar(int numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) {
            return false;
        }
        p.setEstado(Estado.ELIMINADO);
        pedidos.remove(p);
        historial.add("Eliminado: " + p);
        return true;
    }

    /** Devuelve false si el pedido no existe o ya estaba completado. */
    public boolean completar(int numero) {
        Pedido p = buscarPorNumero(numero);
        if (p == null || p.getEstado() != Estado.PENDIENTE) {
            return false;
        }
        p.setEstado(Estado.COMPLETADO);
        historial.add("Completado: " + p);
        return true;
    }

    public boolean actualizar(int numero, String nuevoNombre) {
        Pedido p = buscarPorNumero(numero);
        if (p == null || p.getEstado() != Estado.PENDIENTE) {
            return false;
        }
        p.setNombrePlato(nuevoNombre);
        return true;
    }

    public List<Pedido> buscar(String texto) {
        String t = texto.trim().toLowerCase();
        return pedidos.stream()
                .filter(p -> p.getNombrePlato().toLowerCase().contains(t) || p.getTipo().name().equalsIgnoreCase(t))
                .toList();
    }

    public List<Pedido> porEstado(Estado estado) {
        return pedidos.stream().filter(p -> p.getEstado() == estado).toList();
    }

    public int contarPendientes() {
        return porEstado(Estado.PENDIENTE).size();
    }

    public Map<TipoPlato, Integer> contarPorTipo() {
        Map<TipoPlato, Integer> conteo = new EnumMap<>(TipoPlato.class);
        for (TipoPlato tipo : TipoPlato.values()) {
            conteo.put(tipo, 0);
        }
        for (Pedido p : pedidos) {
            conteo.merge(p.getTipo(), 1, Integer::sum);
        }
        return conteo;
    }

    public List<Pedido> getPedidos() {
        return Collections.unmodifiableList(pedidos);
    }

    public List<String> getHistorial() {
        return Collections.unmodifiableList(historial);
    }
}
