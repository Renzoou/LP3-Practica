package ejercicio1;

import par.Par;

/** Ejercicio 1: uso de la clase genérica Par. */
public class Main {
    public static void main(String[] args) {
        Par<String, Integer> producto = new Par<>("Cuaderno", 12);
        System.out.println("Par creado: " + producto);
        System.out.println("getPrimero(): " + producto.getPrimero());
        System.out.println("getSegundo(): " + producto.getSegundo());

        producto.setPrimero("Lapicero");
        producto.setSegundo(30);
        System.out.println("Después de los set: " + producto);

        Par<Character, Double> nota = new Par<>('A', 18.5);
        System.out.println("Otro par con tipos distintos: " + nota);
    }
}
