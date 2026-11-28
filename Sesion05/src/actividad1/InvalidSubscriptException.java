package actividad1;

/** Se lanza cuando los subíndices pedidos no son válidos. */
public class InvalidSubscriptException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InvalidSubscriptException(String mensaje) {
        super(mensaje);
    }
}
