package ejercicio3.modelo;

import java.util.Random;

/** Enemigo con acciones elegidas al azar. */
public class Enemigo {
    /** Acciones que puede realizar en su turno. */
    public enum Accion { ATACAR, GOLPE_FUERTE, DEFENDER, ESPERAR }

    private final String nombre;
    private final String tipo;
    private final int nivel;
    private int salud;
    private boolean defendiendo = false;

    public Enemigo(String nombre, int salud, int nivel, String tipo) {
        this.nombre = nombre;
        this.salud = salud;
        this.nivel = nivel;
        this.tipo = tipo;
    }

    public String getNombre() { return nombre; }
    public int getSalud() { return salud; }
    public int getNivel() { return nivel; }
    public String getTipo() { return tipo; }

    public boolean estaVivo() {
        return salud > 0;
    }

    /** Probabilidades: atacar 50 %, golpe fuerte 20 %, defender 20 %, esperar 10 %. */
    public Accion elegirAccion(Random azar) {
        int n = azar.nextInt(10);
        if (n < 5) {
            return Accion.ATACAR;
        }
        if (n < 7) {
            return Accion.GOLPE_FUERTE;
        }
        return n < 9 ? Accion.DEFENDER : Accion.ESPERAR;
    }

    /** Daño normal: 4 + 3 por nivel. El golpe fuerte hace el doble. */
    public int atacar(Jugador jugador, boolean fuerte) {
        int danio = 4 + 3 * nivel;
        return jugador.recibirDanio(fuerte ? danio * 2 : danio);
    }

    public void defender() {
        defendiendo = true;
    }

    public void bajarGuardia() {
        defendiendo = false;
    }

    /** Si se está defendiendo recibe solo la mitad del daño. */
    public int recibirDanio(int danio) {
        int real = Math.min(salud, Math.max(0, defendiendo ? danio / 2 : danio));
        salud -= real;
        return real;
    }
}
