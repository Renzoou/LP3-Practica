package par;

import java.util.Objects;

/** Par de elementos que pueden ser de tipos distintos. */
public class Par<F, S> {
    private F primero;
    private S segundo;

    public Par(F primero, S segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    public F getPrimero() {
        return primero;
    }

    public S getSegundo() {
        return segundo;
    }

    public void setPrimero(F primero) {
        this.primero = primero;
    }

    public void setSegundo(S segundo) {
        this.segundo = segundo;
    }

    /** Ejercicio 2: mismos valores en el mismo orden. */
    public boolean esIgual(Par<F, S> otro) {
        return otro != null
                && Objects.equals(primero, otro.primero)
                && Objects.equals(segundo, otro.segundo);
    }

    /** equals se sobrescribe para que ArrayList y otras colecciones comparen pares. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Par<?, ?> otro)) {
            return false;
        }
        return Objects.equals(primero, otro.primero) && Objects.equals(segundo, otro.segundo);
    }

    /** Objetos iguales deben tener el mismo hashCode. */
    @Override
    public int hashCode() {
        return Objects.hash(primero, segundo);
    }

    @Override
    public String toString() {
        return "(Primero: " + primero + ", Segundo: " + segundo + ")";
    }
}
