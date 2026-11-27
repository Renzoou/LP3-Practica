import java.util.Locale;

public class Act1Strategy {

    // Estrategia
    interface Promocion {
        double calcular(double precio, int cantidad);
    }

    static class SinPromocion implements Promocion {
        public double calcular(double precio, int cantidad) {
            return precio * cantidad;
        }
    }

    static class DescuentoPorcentaje implements Promocion {
        private final double porcentaje;

        DescuentoPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }

        public double calcular(double precio, int cantidad) {
            return precio * cantidad * (1 - porcentaje / 100);
        }
    }

    static class DescuentoMonto implements Promocion {
        private final double monto;

        DescuentoMonto(double monto) { this.monto = monto; }

        public double calcular(double precio, int cantidad) {
            return Math.max(0, precio * cantidad - monto);
        }
    }

    static class SegundaUnidadMitad implements Promocion {
        public double calcular(double precio, int cantidad) {
            int pares = cantidad / 2; // una unidad a mitad de precio por par
            return precio * cantidad - pares * precio * 0.5;
        }
    }

    // Contexto
    static class Venta {
        private Promocion promocion = new SinPromocion();

        void setPromocion(Promocion promocion) { this.promocion = promocion; }

        void mostrar(String etiqueta, String producto, double precio, int cantidad) {
            System.out.printf(Locale.US, "%-24s %-11s x%d  Normal: S/ %.2f  Final: S/ %.2f%n",
                    etiqueta, producto, cantidad, precio * cantidad,
                    promocion.calcular(precio, cantidad));
        }
    }

    public static void main(String[] args) {
        Venta venta = new Venta();

        venta.mostrar("Sin promocion", "Mochila", 100, 1);

        venta.setPromocion(new DescuentoPorcentaje(20));
        venta.mostrar("20% de descuento", "Mochila", 100, 1);

        venta.setPromocion(new DescuentoMonto(15));
        venta.mostrar("S/ 15 de descuento", "Cartuchera", 50, 1);

        venta.setPromocion(new SegundaUnidadMitad());
        venta.mostrar("2da unidad a mitad", "Zapatilla", 200, 2);
        venta.mostrar("2da unidad a mitad", "Zapatilla", 200, 3);
    }
}
