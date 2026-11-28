package actividad1.modelo;

/** Un pedido del restaurante. */
public class Pedido {
    private final String nombrePlato;

    public Pedido(String nombrePlato) {
        this.nombrePlato = nombrePlato;
    }

    public String getNombrePlato() {
        return nombrePlato;
    }
}
