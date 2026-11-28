package ejercicio2.modelo;

/** Objeto del inventario. El atributo "poder" es el daño del arma o la curación de la poción. */
public class Item {
    /** Tipos de objeto indicados en la guía. */
    public enum Tipo { ARMA, POCION }

    private final String nombre;
    private int cantidad;
    private final Tipo tipo;
    private final String descripcion;
    private final int poder;

    public Item(String nombre, int cantidad, Tipo tipo, String descripcion, int poder) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del objeto es obligatorio.");
        }
        if (cantidad <= 0 || poder <= 0) {
            throw new IllegalArgumentException("La cantidad y el poder deben ser mayores que cero.");
        }
        this.nombre = nombre.trim();
        this.cantidad = cantidad;
        this.tipo = tipo;
        this.descripcion = descripcion.trim();
        this.poder = poder;
    }

    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public Tipo getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public int getPoder() { return poder; }

    void sumar(int unidades) {
        cantidad += unidades;
    }

    /** Usa el objeto: la poción se consume; el arma no se gasta. */
    public String usarItem() {
        if (tipo == Tipo.ARMA) {
            return "Empuñas " + nombre + ".";
        }
        if (cantidad == 0) {
            return "No quedan unidades de " + nombre + ".";
        }
        cantidad--;
        return "Bebes " + nombre + " (+" + poder + " de salud).";
    }

    @Override
    public String toString() {
        return nombre + " x" + cantidad + " [" + tipo + "]";
    }
}
