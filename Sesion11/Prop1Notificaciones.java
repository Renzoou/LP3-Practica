import java.util.ArrayList;
import java.util.List;

public class Prop1Notificaciones {

    interface Suscriptor {
        void recibir(String tipo, String detalle);
    }

    // Sujeto
    static class Notificacion {
        private final List<Suscriptor> suscriptores = new ArrayList<>();

        boolean agregar(Suscriptor s) {
            if (suscriptores.contains(s)) return false;
            return suscriptores.add(s);
        }

        boolean retirar(Suscriptor s) {
            return suscriptores.remove(s);
        }

        void publicarPromocion(String detalle) { publicar("PROMOCION", detalle); }

        void publicarActualizacion(String detalle) { publicar("ACTUALIZACION", detalle); }

        private void publicar(String tipo, String detalle) {
            System.out.println("\n>> Se publica " + tipo + " (suscritos: " + suscriptores.size() + ")");
            for (Suscriptor s : suscriptores) s.recibir(tipo, detalle);
        }
    }

    // Observador concreto
    static class Usuario implements Suscriptor {
        private final String nombre;

        Usuario(String nombre) { this.nombre = nombre; }

        void suscribirse(Notificacion n) {
            System.out.println(nombre + (n.agregar(this) ? " se suscribio" : " ya estaba suscrito"));
        }

        void desuscribirse(Notificacion n) {
            System.out.println(nombre + (n.retirar(this) ? " se desuscribio" : " no estaba suscrito"));
        }

        public void recibir(String tipo, String detalle) {
            System.out.println("   " + nombre + " recibio [" + tipo + "]: " + detalle);
        }
    }

    public static void main(String[] args) {
        Notificacion tienda = new Notificacion();
        Usuario juan = new Usuario("Juan");
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");

        juan.suscribirse(tienda);
        ana.suscribirse(tienda);
        tienda.publicarPromocion("20% en toda la tienda");

        juan.desuscribirse(tienda);
        tienda.publicarActualizacion("Nuevo stock de audifonos");

        luis.suscribirse(tienda);
        ana.suscribirse(tienda);
        tienda.publicarPromocion("Ultimos dias de oferta");
    }
}
