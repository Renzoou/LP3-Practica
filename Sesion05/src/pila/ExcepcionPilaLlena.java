package pila;

/** Se lanza al intentar meter un elemento en una pila llena. */
public class ExcepcionPilaLlena extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ExcepcionPilaLlena(String mensaje) {
        super(mensaje);
    }
}
