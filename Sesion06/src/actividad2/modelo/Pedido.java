package actividad2.modelo;

/** Pedido con número, nombre del plato y tipo. */
public class Pedido {
    private final int numero;
    private String nombrePlato;
    private final TipoPlato tipo;

    public Pedido(int numero, String nombrePlato, TipoPlato tipo) {
        this.numero = numero;
        this.tipo = tipo;
        setNombrePlato(nombrePlato);
    }

    public int getNumero() { return numero; }
    public String getNombrePlato() { return nombrePlato; }
    public TipoPlato getTipo() { return tipo; }

    public void setNombrePlato(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del plato no puede estar vacío.");
        }
        this.nombrePlato = nombre.trim();
    }

    @Override
    public String toString() {
        return "N° " + numero + " - " + nombrePlato + " (" + tipo + ")";
    }
}
