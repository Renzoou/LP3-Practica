package ejercicio3.controlador;

import ejercicio3.modelo.Enemigo;
import ejercicio3.modelo.Jugador;
import ejercicio3.vista.CombateView;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

/** Controlador del combate: maneja los turnos del jugador y de los enemigos. */
public class CombateController {
    private final Jugador jugador;
    private final List<Enemigo> enemigos;
    private final CombateView vista;
    private final Random azar;

    public CombateController(Jugador jugador, List<Enemigo> enemigos, CombateView vista, Random azar) {
        this.jugador = jugador;
        this.enemigos = enemigos;
        this.vista = vista;
        this.azar = azar;
    }

    public void iniciar() {
        vista.mostrarMensaje("¡Comienza el combate!");
        try {
            int turno = 1;
            while (jugador.estaVivo() && hayEnemigos()) {
                vista.mostrarEstado(turno, jugador, enemigos);
                switch (turnoJugador()) {
                    case HUIR -> {
                        vista.mostrarMensaje("Huyes del combate.");
                        return;
                    }
                    case TURNO_USADO -> {
                        turnoEnemigos();
                        turno++;
                    }
                    case SIN_EFECTO -> { }   // no se gasta el turno
                }
            }
            vista.mostrarMensaje(jugador.estaVivo()
                    ? "\n¡Victoria! Derrotaste a todos los enemigos."
                    : "\nHas sido derrotado.");
        } catch (NoSuchElementException e) {
            vista.mostrarMensaje("Entrada cerrada.");
        }
    }

    private enum Resultado { TURNO_USADO, SIN_EFECTO, HUIR }

    private Resultado turnoJugador() {
        switch (vista.pedirAccion()) {
            case "1" -> {
                return atacar();
            }
            case "2" -> {
                try {
                    vista.mostrarMensaje(jugador.usarObjeto(vista.leer("Nombre del objeto: ")));
                    return Resultado.TURNO_USADO;
                } catch (IllegalArgumentException e) {
                    vista.mostrarMensaje(e.getMessage());
                    return Resultado.SIN_EFECTO;
                }
            }
            case "3" -> {
                vista.mostrarInventario(jugador.getInventario().obtenerItems());
                return Resultado.SIN_EFECTO;
            }
            case "4" -> {
                return Resultado.HUIR;
            }
            default -> {
                vista.mostrarMensaje("Acción no válida.");
                return Resultado.SIN_EFECTO;
            }
        }
    }

    private Resultado atacar() {
        Enemigo objetivo;
        try {
            objetivo = enemigos.get(Integer.parseInt(vista.leer("Número del enemigo: ")) - 1);
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            vista.mostrarMensaje("Ese enemigo no existe.");
            return Resultado.SIN_EFECTO;
        }
        if (!objetivo.estaVivo()) {
            vista.mostrarMensaje("Ese enemigo ya fue derrotado.");
            return Resultado.SIN_EFECTO;
        }
        int danio = jugador.atacar(objetivo);
        vista.mostrarMensaje(jugador.getNombre() + " ataca a " + objetivo.getNombre() + ": " + danio + " de daño.");
        if (!objetivo.estaVivo()) {
            vista.mostrarMensaje(objetivo.getNombre() + " ha sido derrotado.");
        }
        return Resultado.TURNO_USADO;
    }

    /** Cada enemigo vivo realiza una acción aleatoria. */
    private void turnoEnemigos() {
        for (Enemigo e : enemigos) {
            if (!e.estaVivo() || !jugador.estaVivo()) {
                continue;
            }
            e.bajarGuardia();   // la defensa dura solo hasta su siguiente turno
            switch (e.elegirAccion(azar)) {
                case ATACAR -> vista.mostrarMensaje(e.getNombre() + " ataca: "
                        + e.atacar(jugador, false) + " de daño.");
                case GOLPE_FUERTE -> vista.mostrarMensaje(e.getNombre() + " lanza un golpe fuerte: "
                        + e.atacar(jugador, true) + " de daño.");
                case DEFENDER -> {
                    e.defender();
                    vista.mostrarMensaje(e.getNombre() + " se defiende.");
                }
                case ESPERAR -> vista.mostrarMensaje(e.getNombre() + " duda y no hace nada.");
            }
        }
    }

    private boolean hayEnemigos() {
        return enemigos.stream().anyMatch(Enemigo::estaVivo);
    }
}
