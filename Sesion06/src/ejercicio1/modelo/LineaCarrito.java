package ejercicio1.modelo;

/** Un producto del carrito con su cantidad. */
public record LineaCarrito(Producto producto, int cantidad) {
    public double importe() {
        return producto.getPrecio() * cantidad;
    }
}
