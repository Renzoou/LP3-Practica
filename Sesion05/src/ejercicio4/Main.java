package ejercicio4;

import par.Contenedor;
import par.Par;
import par.Persona;

/** Ejercicio 4: uso del contenedor de pares. */
public class Main {
    public static void main(String[] args) {
        Contenedor<String, Integer> inventario = new Contenedor<>();
        System.out.println("Contenedor recién creado:");
        inventario.mostrarPares();

        inventario.agregarPar("Teclado", 10);
        inventario.agregarPar("Mouse", 15);
        inventario.agregarPar("Monitor", 4);
        System.out.println("\nDespués de agregarPar:");
        inventario.mostrarPares();

        System.out.println("\nobtenerPar(1): " + inventario.obtenerPar(1));

        int unidades = 0;
        for (Par<String, Integer> par : inventario.obtenerTodosLosPares()) {
            unidades += par.getSegundo();
        }
        System.out.println("obtenerTodosLosPares(): " + inventario.obtenerTodosLosPares().size()
                + " pares, " + unidades + " unidades en total");

        try {
            inventario.obtenerPar(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("obtenerPar(5): " + e.getMessage());
        }

        Contenedor<Persona, String> alumnos = new Contenedor<>();
        alumnos.agregarPar(new Persona("Lucía", 22), "Sistemas");
        alumnos.agregarPar(new Persona("Mario", 24), "Industrial");
        System.out.println("\nContenedor<Persona, String>:");
        alumnos.mostrarPares();
    }
}
