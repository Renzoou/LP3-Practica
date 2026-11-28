package actividad3.modelo;

/** Pedido con número, nombre, tipo y estado. */
public class Pedido {
    private final int numero;
    private String nombrePlato;
    private final TipoPlato tipo;
    private Estado estado = Estado.PENDIENTE;

    public Pedido(int numero, String nombrePlato, TipoPlato tipo) {
        this.numero = numero;
        this.tipo = tipo;
        setNombrePlato(nombrePlato);
    }

    public int getNumero() { return numero; }
    public String getNombrePlato() { return nombrePlato; }
    public TipoPlato getTipo() { return tipo; }
    public Estado getEstado() { return estado; }

    public void setNombrePlato(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del plato no puede estar vacío.");
        }
        this.nombrePlato = nombre.trim();
    }

    // solo el modelo (mismo paquete) puede cambiar el estado
    void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "N° " + numero + " - " + nombrePlato + " (" + tipo + ") [" + estado + "]";
    }
}
