package actividad3;

import java.util.Objects;

/** Actividad 3: uso de esIgualA con distintos tipos. */
public class Main {

    /** Ejecuta la comparación y muestra el resultado o la excepción que ocurre. */
    private static <T> void probar(String llamada, T a, T b) {
        try {
            System.out.printf("%-34s -> %b%n", llamada, IgualGenerico.esIgualA(a, b));
        } catch (NullPointerException e) {
            System.out.printf("%-34s -> NullPointerException%n", llamada);
        }
    }

    public static void main(String[] args) {
        System.out.println("Tipos primitivos (se convierten a sus clases envoltorio):");
        probar("esIgualA(5, 5)", 5, 5);
        probar("esIgualA(2.5, 3.5)", 2.5, 3.5);
        probar("esIgualA('a', 'a')", 'a', 'a');
        probar("esIgualA(true, false)", true, false);

        System.out.println("\nObject (compara referencias):");
        Object uno = new Object();
        Object dos = new Object();
        probar("esIgualA(uno, uno)", uno, uno);
        probar("esIgualA(uno, dos)", uno, dos);

        System.out.println("\nInteger y String (comparan el contenido):");
        Integer x = 1000;
        Integer y = 1000;
        probar("esIgualA(x, y) con 1000 y 1000", x, y);
        System.out.println("(en cambio x == y devuelve " + (x == y) + ")");
        probar("esIgualA(\"Java\", \"Java\")", "Java", new String("Java"));
        probar("esIgualA(\"Java\", \"java\")", "Java", "java");
        probar("esIgualA(1, \"1\")", 1, "1");

        System.out.println("\nValores null:");
        probar("esIgualA(\"Java\", null)", "Java", null);
        probar("esIgualA(null, \"Java\")", null, "Java");
        probar("esIgualA(null, null)", null, null);

        System.out.println("\nAlternativa segura, Objects.equals:");
        System.out.println("Objects.equals(null, \"Java\") -> " + Objects.equals(null, "Java"));
        System.out.println("Objects.equals(null, null)   -> " + Objects.equals(null, null));
    }
}
