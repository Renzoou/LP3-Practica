// Un registro de la tabla productos (4 campos)
public class Producto {
    public static final String[] CAMPOS = {"id", "nombre", "precio", "stock"};

    private final int id;
    private final String nombre;
    private final double precio;
    private final int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // devuelve el valor de un campo a partir de su nombre
    public Object valor(String campo) {
        return switch (campo) {
            case "id" -> id;
            case "nombre" -> nombre;
            case "precio" -> precio;
            case "stock" -> stock;
            default -> throw new IllegalArgumentException("No existe el campo " + campo);
        };
    }
}
