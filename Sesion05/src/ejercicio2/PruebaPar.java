package ejercicio2;

import par.Par;

/** Ejercicio 2: pruebas del método esIgual de la clase Par. */
public class PruebaPar {

    private static <F, S> void comparar(Par<F, S> a, Par<F, S> b) {
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println("A.esIgual(B) -> " + a.esIgual(b) + "\n");
    }

    public static void main(String[] args) {
        comparar(new Par<>("Ana", 20), new Par<>("Ana", 20));
        comparar(new Par<>("Ana", 20), new Par<>("Ana", 21));
        comparar(new Par<>("uno", "dos"), new Par<>("dos", "uno"));
        comparar(new Par<>("x", null), new Par<>("x", null));

        Par<String, Integer> par = new Par<>("Ana", 20);
        System.out.println("par.esIgual(null) -> " + par.esIgual(null));
        System.out.println("par == copia      -> " + (par == new Par<>("Ana", 20)));
        System.out.println("par.equals(copia) -> " + par.equals(new Par<>("Ana", 20)));
    }
}
