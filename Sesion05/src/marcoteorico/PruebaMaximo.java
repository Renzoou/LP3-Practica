package marcoteorico;

/** Ejemplo del marco teórico: método genérico con un límite "extends Comparable". */
public class PruebaMaximo {

    /** Devuelve el mayor de tres objetos que se pueden comparar entre sí. */
    public static <T extends Comparable<T>> T maximo(T x, T y, T z) {
        T max = x;                       // se asume que x es el mayor
        if (y.compareTo(max) > 0) {
            max = y;                     // y es el mayor hasta ahora
        }
        if (z.compareTo(max) > 0) {
            max = z;                     // z es el mayor
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.printf("Máximo de %d, %d y %d es %d%n", 3, 4, 5, maximo(3, 4, 5));
        System.out.printf("Máximo de %.1f, %.1f y %.1f es %.1f%n", 6.6, 8.8, 7.7, maximo(6.6, 8.8, 7.7));
        System.out.printf("Máximo de %s, %s y %s es %s%n", "pera", "manzana", "naranja",
                maximo("pera", "manzana", "naranja"));
    }
}
