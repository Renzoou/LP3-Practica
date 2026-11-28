package actividad4;

import pila.Pila;

/** Actividad 4: comparación de pilas con esIgual. */
public class Main {

    /** Crea una pila con la capacidad indicada y mete los elementos en orden. */
    @SafeVarargs
    private static <E> Pila<E> crear(int capacidad, E... elementos) {
        Pila<E> pila = new Pila<>(capacidad);
        for (E e : elementos) {
            pila.push(e);
        }
        return pila;
    }

    private static <E> void comparar(String caso, Pila<E> a, Pila<E> b) {
        System.out.println(caso);
        System.out.println("  A = " + a);
        System.out.println("  B = " + b);
        System.out.println("  A.esIgual(B) -> " + a.esIgual(b));
    }

    public static void main(String[] args) {
        Pila<Integer> a = crear(5, 1, 2, 3);
        comparar("1) Mismos elementos y mismo orden", a, crear(5, 1, 2, 3));
        comparar("2) Mismos elementos en otro orden", a, crear(5, 3, 2, 1));
        comparar("3) Distinta cantidad de elementos", a, crear(5, 1, 2));
        comparar("4) Distinta capacidad, mismo contenido", a, crear(20, 1, 2, 3));
        comparar("5) Dos pilas vacías", new Pila<Integer>(), new Pila<Integer>(3));
        comparar("6) Pilas de texto", crear(3, "x", "y"), crear(3, "x", "z"));

        System.out.println("\nLas pilas no se modificaron: A = " + a + " (" + a.cantidad() + " elementos)");
        System.out.println("Al sacar el tope de A se obtiene " + a.pop());
    }
}
