package ejercicio2.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Modelo del inventario. */
public class InventarioModel {
    private final List<Item> items = new ArrayList<>();

    /** Si ya existe un objeto con el mismo nombre y tipo, suma las cantidades. */
    public void agregarItem(Item item) {
        Item existente = buscarItem(item.getNombre());
        if (existente == null) {
            items.add(item);
        } else if (existente.getTipo() == item.getTipo()) {
            existente.sumar(item.getCantidad());
        } else {
            throw new IllegalArgumentException("Ya existe un objeto con ese nombre y otro tipo.");
        }
    }

    public boolean eliminarItem(Item item) {
        return items.remove(item);
    }

    public List<Item> obtenerItems() {
        return Collections.unmodifiableList(items);
    }

    /** Devuelve el objeto con ese nombre o null. */
    public Item buscarItem(String nombre) {
        for (Item i : items) {
            if (i.getNombre().equalsIgnoreCase(nombre.trim())) {
                return i;
            }
        }
        return null;
    }
}
