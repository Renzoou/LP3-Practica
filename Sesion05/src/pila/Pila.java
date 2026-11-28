package pila;

import java.util.Objects;
import java.util.StringJoiner;

/** Pila genérica (último en entrar, primero en salir). */
public class Pila<E> {
    private final int tamanio;      // capacidad máxima de la pila
    private int superior;           // posición del elemento superior (-1 = vacía)
    private final E[] elementos;    // arreglo que almacena los elementos

    /** Crea una pila de 10 elementos. */
    public Pila() {
        this(10);
    }

    /** Crea una pila con la capacidad indicada (10 si el valor no es positivo). */
    @SuppressWarnings("unchecked")
    public Pila(int s) {
        tamanio = s > 0 ? s : 10;
        superior = -1;
        // no se puede escribir new E[...]: se crea Object[] y se convierte
        elementos = (E[]) new Object[tamanio];
    }

    /** Mete un elemento en el tope. */
    public void push(E valorAMeter) {
        if (superior == tamanio - 1) {
            throw new ExcepcionPilaLlena(String.format("La pila está llena, no se puede meter %s", valorAMeter));
        }
        elementos[++superior] = valorAMeter;
    }

    /** Saca y devuelve el elemento del tope. */
    public E pop() {
        if (superior == -1) {
            throw new ExcepcionPilaVacia("Pila vacía, no se puede sacar");
        }
        E valor = elementos[superior];
        elementos[superior--] = null;   // se libera la referencia
        return valor;
    }

    /** Actividad 2: busca desde el tope hacia el fondo sin modificar la pila. */
    public boolean contains(E elemento) {
        for (int i = superior; i >= 0; i--) {
            if (Objects.equals(elementos[i], elemento)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Actividad 4: dos pilas son iguales si tienen la misma cantidad de elementos
     * y los mismos valores en el mismo orden. No modifica ninguna de las dos.
     */
    public boolean esIgual(Pila<E> otraPila) {
        if (otraPila == null || superior != otraPila.superior) {
            return false;
        }
        for (int i = superior; i >= 0; i--) {
            if (!Objects.equals(elementos[i], otraPila.elementos[i])) {
                return false;
            }
        }
        return true;
    }

    /** Cantidad de elementos guardados. */
    public int cantidad() {
        return superior + 1;
    }

    /** Muestra la pila desde el fondo hasta el tope. */
    @Override
    public String toString() {
        StringJoiner texto = new StringJoiner(", ", "[", "] <- tope");
        for (int i = 0; i <= superior; i++) {
            texto.add(String.valueOf(elementos[i]));
        }
        return texto.toString();
    }
}
