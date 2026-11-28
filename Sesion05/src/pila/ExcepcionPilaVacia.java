package pila;

/** Se lanza al intentar sacar un elemento de una pila vacía. */
public class ExcepcionPilaVacia extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ExcepcionPilaVacia(String mensaje) {
        super(mensaje);
    }
}
