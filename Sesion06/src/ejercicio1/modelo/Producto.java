package ejercicio1.modelo;

import java.util.Locale;

/** Producto del catálogo. */
public class Producto {
    private final String codigo;
    private final String nombre;
    private final double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        if (codigo.isBlank() || nombre.isBlank()) {
            throw new IllegalArgumentException("El código y el nombre son obligatorios.");
        }
        if (!(precio > 0) || stock < 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero y el stock no negativo.");
        }
        this.codigo = codigo.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.precio = precio;
        this.stock = stock;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    void reducirStock(int cantidad) {
        stock -= cantidad;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%-5s %-18s S/ %8.2f  stock: %d", codigo, nombre, precio, stock);
    }
}
