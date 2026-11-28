package actividad2;

import pila.ExcepcionPilaLlena;
import pila.ExcepcionPilaVacia;
import pila.Pila;

/** Actividad 2: prueba de la pila genérica y del método contains. */
public class Main {

    /** Método genérico: mete los elementos de un arreglo en una pila. */
    public static <T> void probarPush(String nombre, Pila<T> pila, T[] elementos) {
        System.out.printf("%nMetiendo elementos a %s%n", nombre);
        try {
            for (T elemento : elementos) {
                System.out.printf("%s ", elemento);
                pila.push(elemento);
            }
            System.out.println();
        } catch (ExcepcionPilaLlena e) {
            System.out.println("\nExcepcionPilaLlena: " + e.getMessage());
        }
    }

    /** Método genérico: saca elementos hasta que la pila quede vacía. */
    public static <T> void probarPop(String nombre, Pila<T> pila) {
        System.out.printf("%nSacando elementos de %s%n", nombre);
        try {
            while (true) {
                System.out.printf("%s ", pila.pop());
            }
        } catch (ExcepcionPilaVacia e) {
            System.out.println("\nExcepcionPilaVacia: " + e.getMessage());
        }
    }

    /** Método genérico: muestra el resultado de contains. */
    public static <T> void probarContains(Pila<T> pila, T elemento) {
        System.out.printf("¿Contiene %s? %b%n", elemento, pila.contains(elemento));
    }

    public static void main(String[] args) {
        Double[] elementosDouble = {1.1, 2.2, 3.3, 4.4, 5.5, 6.6};
        Integer[] elementosInteger = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        Pila<Double> pilaDouble = new Pila<>(5);
        Pila<Integer> pilaInteger = new Pila<>(10);

        probarPush("pilaDouble", pilaDouble, elementosDouble);
        System.out.println("pilaDouble = " + pilaDouble);
        probarContains(pilaDouble, 3.3);
        probarContains(pilaDouble, 6.6);
        System.out.println("pilaDouble = " + pilaDouble + "  (sin cambios)");
        probarPop("pilaDouble", pilaDouble);
        probarContains(pilaDouble, 3.3);

        probarPush("pilaInteger", pilaInteger, elementosInteger);
        probarContains(pilaInteger, 10);
        probarContains(pilaInteger, 1);
        probarContains(pilaInteger, 11);
        probarPop("pilaInteger", pilaInteger);

        Pila<String> pilaString = new Pila<>();
        probarPush("pilaString", pilaString, new String[] {"uno", "dos", "tres"});
        probarContains(pilaString, "dos");
        probarContains(pilaString, "cuatro");
    }
}
