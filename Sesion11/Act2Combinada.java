import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;

public class Act2Combinada {

    // ===== OBSERVER =====
    interface Observador {
        void actualizar(String mensaje);
    }

    static class Cliente implements Observador {
        private final String nombre;
        Cliente(String nombre) { this.nombre = nombre; }
        public void actualizar(String mensaje) {
            System.out.println("   [" + nombre + "] " + mensaje);
        }
    }

    // ===== STRATEGY =====
    interface Descuento {
        double aplicar(double total);
    }

    static class SinDescuento implements Descuento {
        public double aplicar(double total) { return total; }
    }

    static class CyberDay implements Descuento {
        public double aplicar(double total) { return total * 0.80; }
    }

    // Sujeto del Observer y contexto del Strategy
    static class Pedido {
        private final List<Observador> observadores = new ArrayList<>();
        private final List<String> productos = new ArrayList<>();
        private final List<Double> precios = new ArrayList<>();
        private Descuento descuento = new SinDescuento();

        void suscribir(Observador o) { observadores.add(o); }

        void setDescuento(Descuento descuento) {
            this.descuento = descuento;
            avisar("Se actualizo el descuento");
        }

        void agregar(String producto, double precio) {
            productos.add(producto);
            precios.add(precio);
            avisar("Agregado: " + producto);
        }

        void quitarUltimo() {
            int i = productos.size() - 1;
            String producto = productos.remove(i);
            precios.remove(i);
            avisar("Retirado: " + producto);
        }

        double total() {
            double suma = 0;
            for (double p : precios) suma += p;
            return descuento.aplicar(suma);
        }

        private void avisar(String evento) {
            String mensaje = String.format(Locale.US, "%s. Total: S/ %.2f", evento, total());
            for (Observador o : observadores) o.actualizar(mensaje);
        }
    }

    // ===== COMMAND =====
    interface Comando {
        void ejecutar();
        void deshacer();
    }

    static class AgregarProducto implements Comando {
        private final Pedido pedido;
        private final String producto;
        private final double precio;

        AgregarProducto(Pedido pedido, String producto, double precio) {
            this.pedido = pedido;
            this.producto = producto;
            this.precio = precio;
        }
        public void ejecutar() { pedido.agregar(producto, precio); }
        public void deshacer() { pedido.quitarUltimo(); }
    }

    static class Caja {
        private final Deque<Comando> historial = new ArrayDeque<>();

        void ejecutar(Comando c) {
            c.ejecutar();
            historial.push(c);
        }

        void deshacer() {
            if (historial.isEmpty()) {
                System.out.println("No hay acciones para deshacer");
                return;
            }
            historial.pop().deshacer();
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.suscribir(new Cliente("Jani"));
        pedido.suscribir(new Cliente("Renzo"));
        Caja caja = new Caja();

        System.out.println("1) Agregar productos");
        caja.ejecutar(new AgregarProducto(pedido, "Teclado", 100));
        caja.ejecutar(new AgregarProducto(pedido, "Mouse", 60));

        System.out.println("2) Aplicar CyberDay (20%)");
        pedido.setDescuento(new CyberDay());

        System.out.println("3) Deshacer la ultima compra");
        caja.deshacer();

        System.out.println("4) Quitar el descuento");
        pedido.setDescuento(new SinDescuento());

        System.out.println("5) Deshacer dos veces");
        caja.deshacer();
        caja.deshacer();
    }
}
