package actividad2.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Modelo: datos y reglas de los pedidos. */
public class PedidoModelo {
    private final List<Pedido> pedidos = new ArrayList<>();
    private int siguienteNumero = 1;

    public Pedido agregar(String nombre, TipoPlato tipo) {
        Pedido pedido = new Pedido(siguienteNumero, nombre, tipo);
        siguienteNumero++;
        pedidos.add(pedido);
        return pedido;
    }

    /** Devuelve el pedido con ese número o null si no existe. */
    public Pedido buscarPorNumero(int numero) {
        for (Pedido p : pedidos) {
            if (p.getNumero() == numero) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminar(int numero) {
        return pedidos.removeIf(p -> p.getNumero() == numero);
    }

    public boolean actualizar(int numero, String nuevoNombre) {
        Pedido p = buscarPorNumero(numero);
        if (p == null) {
            return false;
        }
        p.setNombrePlato(nuevoNombre);
        return true;
    }

    /** Busca por parte del nombre o por el tipo, sin distinguir mayúsculas. */
    public List<Pedido> buscar(String texto) {
        String t = texto.trim().toLowerCase();
        List<Pedido> hallados = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (p.getNombrePlato().toLowerCase().contains(t) || p.getTipo().name().equalsIgnoreCase(t)) {
                hallados.add(p);
            }
        }
        return hallados;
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
}
