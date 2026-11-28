package ejercicio3;

import par.Par;
import par.Persona;

/** Ejercicio 3: método genérico estático imprimirPar. */
public class Main {

    /** Sirve para un par de cualquier combinación de tipos. */
    public static <F, S> void imprimirPar(Par<F, S> par) {
        System.out.println(par);
    }

    public static void main(String[] args) {
        System.out.println("Par<String, Integer>:");
        imprimirPar(new Par<>("Edad", 21));

        System.out.println("Par<Double, Boolean>:");
        imprimirPar(new Par<>(15.5, true));

        System.out.println("Par<Persona, Integer>:");
        imprimirPar(new Par<>(new Persona("Lucía", 22), 1));
    }
}
