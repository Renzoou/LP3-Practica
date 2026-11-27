import java.util.ArrayList;
import java.util.List;

public class Act1Observer {

    // Observador
    interface Observador {
        void actualizar(String mensaje);
    }

    // Sujeto
    interface Sujeto {
        void suscribir(Observador o);
        void desuscribir(Observador o);
        void notificar(String mensaje);
    }

    static class CentroNotificaciones implements Sujeto {
        private final List<Observador> observadores = new ArrayList<>();

        public void suscribir(Observador o) {
            if (!observadores.contains(o)) observadores.add(o);
        }

        public void desuscribir(Observador o) {
            observadores.remove(o);
        }

        public void notificar(String mensaje) {
            System.out.println("\n>> Nueva notificacion: " + mensaje);
            for (Observador o : observadores) o.actualizar(mensaje);
        }
    }

    // Observador concreto
    static class Usuario implements Observador {
        private final String nombre;

        Usuario(String nombre) { this.nombre = nombre; }

        public void actualizar(String mensaje) {
            System.out.println("   " + nombre + " recibio: " + mensaje);
        }
    }

    public static void main(String[] args) {
        CentroNotificaciones centro = new CentroNotificaciones();
        Usuario jani = new Usuario("Jani");
        Usuario rosi = new Usuario("Rosi");
        Usuario mafer = new Usuario("Mafer");

        centro.suscribir(jani);
        centro.suscribir(rosi);
        centro.suscribir(mafer);
        centro.notificar("Nuevo evento en el sistema");

        centro.desuscribir(rosi);
        centro.notificar("El evento esta comenzando");

        centro.suscribir(rosi);
        centro.suscribir(rosi); // no se duplica
        centro.notificar("Gracias por participar");
    }
}
