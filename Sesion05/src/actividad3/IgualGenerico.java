package actividad3;

/** Contiene la versión genérica simple de esIgualA. */
public class IgualGenerico {

    /** Compara los dos argumentos con el método equals del primero. */
    public static <T> boolean esIgualA(T primero, T segundo) {
        return primero.equals(segundo);
    }
}
