package par;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Ejercicio 4: almacena varios pares en un ArrayList. */
public class Contenedor<F, S> {
    private final ArrayList<Par<F, S>> pares = new ArrayList<>();

    public void agregarPar(F primero, S segundo) {
        pares.add(new Par<>(primero, segundo));
    }

    /** Devuelve el par de la posición indicada (la primera es 0). */
    public Par<F, S> obtenerPar(int indice) {
        if (indice < 0 || indice >= pares.size()) {
            throw new IndexOutOfBoundsException("No existe un par en la posición " + indice);
        }
        return pares.get(indice);
    }

    /** Lista de solo lectura: para agregar se usa agregarPar. */
    public List<Par<F, S>> obtenerTodosLosPares() {
        return Collections.unmodifiableList(pares);
    }

    public void mostrarPares() {
        if (pares.isEmpty()) {
            System.out.println("El contenedor está vacío.");
            return;
        }
        for (int i = 0; i < pares.size(); i++) {
            System.out.println("[" + i + "] " + pares.get(i));
        }
    }
}
