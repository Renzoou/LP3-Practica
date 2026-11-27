import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Prop2Descuentos {

    static class Producto {
        private final String nombre;
        private final double precio;

        Producto(String nombre, double precio) {
            this.nombre = nombre;
            this.precio = precio;
        }
        String getNombre() { return nombre; }
        double getPrecio() { return precio; }
    }

    // Estrategia
    interface EstrategiaDescuento {
        double calcular(List<Producto> productos);
    }

    static double sumar(List<Producto> productos) {
        double total = 0;
        for (Producto p : productos) total += p.getPrecio();
        return total;
    }

    static class SinDescuento implements EstrategiaDescuento {
        public double calcular(List<Producto> productos) {
            return sumar(productos);
        }
    }

    static class DescuentoFijo implements EstrategiaDescuento {
        public double calcular(List<Producto> productos) {
            return sumar(productos) * 0.90;
        }
    }

    static class DescuentoPorcentual implements EstrategiaDescuento {
        public double calcular(List<Producto> productos) {
            boolean dosIguales = productos.size() == 2
                    && productos.get(0).getNombre().equalsIgnoreCase(productos.get(1).getNombre());
            return dosIguales ? sumar(productos) * 0.70 : sumar(productos);
        }
    }

    static class DescuentoPorcentualAcumulado implements EstrategiaDescuento {
        public double calcular(List<Producto> productos) {
            if (productos.size() < 3) return sumar(productos);
            double menor = productos.get(0).getPrecio();
            for (Producto p : productos) menor = Math.min(menor, p.getPrecio());
            return sumar(productos) - menor * 0.50;
        }
    }

    // Contexto
    static class CalculadoraDePrecios {
        private EstrategiaDescuento estrategia = new SinDescuento();

        void setEstrategia(EstrategiaDescuento estrategia) { this.estrategia = estrategia; }

        double calcularPrecioFinal(List<Producto> productos) {
            return estrategia.calcular(productos);
        }
    }

    static String leer(Scanner sc, String texto) {
        System.out.print(texto);
        return sc.hasNextLine() ? sc.nextLine().trim() : "0";
    }

    static void agregar(Scanner sc, List<Producto> carrito) {
        String nombre = leer(sc, "Nombre: ");
        try {
            double precio = Double.parseDouble(leer(sc, "Precio: ").replace(',', '.'));
            if (nombre.isEmpty() || precio <= 0) {
                System.out.println("Datos no validos");
                return;
            }
            carrito.add(new Producto(nombre, precio));
            System.out.println("Producto agregado");
        } catch (NumberFormatException e) {
            System.out.println("El precio debe ser un numero");
        }
    }

    static void calcular(Scanner sc, List<Producto> carrito) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito esta vacio");
            return;
        }
        System.out.println("a) Sin descuento  b) Fijo 10%  c) 2 iguales 30%  d) Acumulado");
        EstrategiaDescuento elegida;
        switch (leer(sc, "Estrategia: ").toLowerCase()) {
            case "a": elegida = new SinDescuento(); break;
            case "b": elegida = new DescuentoFijo(); break;
            case "c": elegida = new DescuentoPorcentual(); break;
            case "d": elegida = new DescuentoPorcentualAcumulado(); break;
            default:
                System.out.println("Opcion no valida");
                return;
        }
        CalculadoraDePrecios calculadora = new CalculadoraDePrecios();
        calculadora.setEstrategia(elegida);
        System.out.printf(Locale.US, "Total original: %.2f%n", sumar(carrito));
        System.out.printf(Locale.US, "Total final:    %.2f%n", calculadora.calcularPrecioFinal(carrito));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Producto> carrito = new ArrayList<>();
        while (true) {
            System.out.println("\n1) Agregar  2) Calcular  3) Vaciar  0) Salir");
            switch (leer(sc, "Opcion: ")) {
                case "1": agregar(sc, carrito); break;
                case "2": calcular(sc, carrito); break;
                case "3": carrito.clear(); System.out.println("Carrito vacio"); break;
                case "0": System.out.println("Hasta luego"); return;
                default: System.out.println("Opcion no valida");
            }
        }
    }
}
