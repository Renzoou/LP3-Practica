package ejercicio1.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Modelo de la tienda: catálogo, carrito, reglas de descuento y envío, e historial.
 */
public class TiendaModelo {
    /** Desde este monto (ya con descuento) el envío dentro de Arequipa es gratis. */
    public static final double ENVIO_GRATIS_DESDE = 150;

    private final Map<String, Producto> catalogo = new LinkedHashMap<>();
    private final Map<String, Integer> carrito = new LinkedHashMap<>();   // código -> cantidad
    private final List<Compra> historial = new ArrayList<>();
    private double porcentajeDescuento = 0;
    private Destino destino = Destino.RECOJO;

    /** Destinos de entrega y su costo. */
    public enum Destino {
        RECOJO("Recojo en tienda", 0), AREQUIPA("Arequipa", 10), OTRA_REGION("Otra región", 25);

        private final String nombre;
        private final double costo;

        Destino(String nombre, double costo) {
            this.nombre = nombre;
            this.costo = costo;
        }

        public String getNombre() { return nombre; }
    }

    public void agregarProducto(Producto p) {
        if (catalogo.containsKey(p.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un producto con el código " + p.getCodigo());
        }
        catalogo.put(p.getCodigo(), p);
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(catalogo.values());
    }

    private Producto obtener(String codigo) {
        Producto p = catalogo.get(codigo.trim().toUpperCase());
        if (p == null) {
            throw new IllegalArgumentException("No existe el producto " + codigo);
        }
        return p;
    }

    public void agregarAlCarrito(String codigo, int cantidad) {
        Producto p = obtener(codigo);
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        int yaEnCarrito = carrito.getOrDefault(p.getCodigo(), 0);
        if (cantidad > p.getStock() - yaEnCarrito) {
            throw new IllegalArgumentException("Stock insuficiente. Disponible: " + (p.getStock() - yaEnCarrito));
        }
        carrito.put(p.getCodigo(), yaEnCarrito + cantidad);
    }

    public boolean eliminarDelCarrito(String codigo) {
        return carrito.remove(codigo.trim().toUpperCase()) != null;
    }

    public List<LineaCarrito> getCarrito() {
        List<LineaCarrito> lineas = new ArrayList<>();
        carrito.forEach((codigo, cantidad) -> lineas.add(new LineaCarrito(catalogo.get(codigo), cantidad)));
        return lineas;
    }

    /** Cupones disponibles: ESTUDIANTE (10 %) y AHORRO20 (20 % desde S/ 200). */
    public void aplicarCupon(String cupon) {
        switch (cupon.trim().toUpperCase()) {
            case "ESTUDIANTE" -> porcentajeDescuento = 0.10;
            case "AHORRO20" -> {
                if (subtotal() < 200) {
                    throw new IllegalArgumentException("AHORRO20 requiere un subtotal de S/ 200 o más.");
                }
                porcentajeDescuento = 0.20;
            }
            default -> throw new IllegalArgumentException("Cupón no válido.");
        }
    }

    public void elegirDestino(Destino nuevo) {
        destino = nuevo;
    }

    public Destino getDestino() {
        return destino;
    }

    private double subtotal() {
        return getCarrito().stream().mapToDouble(LineaCarrito::importe).sum();
    }

    private static double redondear(double monto) {
        return Math.round(monto * 100) / 100.0;
    }

    /** Calcula subtotal, descuento, envío y total del carrito actual. */
    public Resumen calcularResumen() {
        double subtotal = redondear(subtotal());
        double porcentaje = porcentajeDescuento;
        if (porcentaje == 0.20 && subtotal < 200) {
            porcentaje = 0;   // el carrito bajó del mínimo del cupón
        }
        double descuento = redondear(subtotal * porcentaje);
        double envio = destino.costo;
        if (subtotal == 0 || destino == Destino.AREQUIPA && subtotal - descuento >= ENVIO_GRATIS_DESDE) {
            envio = 0;
        }
        return new Resumen(subtotal, descuento, envio, redondear(subtotal - descuento + envio));
    }

    /** Descuenta el stock, guarda la compra en el historial y vacía el carrito. */
    public Compra comprar() {
        if (carrito.isEmpty()) {
            throw new IllegalStateException("El carrito está vacío.");
        }
        Compra compra = new Compra(historial.size() + 1, getCarrito(), calcularResumen());
        compra.lineas().forEach(l -> l.producto().reducirStock(l.cantidad()));
        historial.add(compra);
        carrito.clear();
        porcentajeDescuento = 0;
        destino = Destino.RECOJO;
        return compra;
    }

    public List<Compra> getHistorial() {
        return Collections.unmodifiableList(historial);
    }
}
