package ejercicio3.modelo;

import ejercicio2.modelo.InventarioModel;
import ejercicio2.modelo.Item;

/** Jugador: usa el inventario desarrollado en el ejercicio 2. */
public class Jugador {
    private final String nombre;
    private final int saludMaxima;
    private int salud;
    private final int nivel;
    private final InventarioModel inventario;
    private Item equipado;   // arma en la mano; null si no tiene

    public Jugador(String nombre, int salud, int nivel, InventarioModel inventario) {
        this.nombre = nombre;
        this.saludMaxima = salud;
        this.salud = salud;
        this.nivel = nivel;
        this.inventario = inventario;
    }

    public String getNombre() { return nombre; }
    public int getSalud() { return salud; }
    public int getSaludMaxima() { return saludMaxima; }
    public int getNivel() { return nivel; }
    public InventarioModel getInventario() { return inventario; }
    public Item getEquipado() { return equipado; }

    public boolean estaVivo() {
        return salud > 0;
    }

    /** El daño depende del arma equipada: poder + 2 por nivel; sin arma, 3 + nivel. */
    public int calcularAtaque() {
        return equipado == null ? 3 + nivel : equipado.getPoder() + 2 * nivel;
    }

    /** Ataca al enemigo y devuelve el daño que realmente recibió. */
    public int atacar(Enemigo enemigo) {
        return enemigo.recibirDanio(calcularAtaque());
    }

    /** Usar un arma la equipa; usar una poción cura y la consume. */
    public String usarObjeto(String nombreObjeto) {
        Item item = inventario.buscarItem(nombreObjeto);
        if (item == null) {
            throw new IllegalArgumentException("No tienes ese objeto.");
        }
        if (item.getTipo() == Item.Tipo.ARMA) {
            equipado = item;
            return item.usarItem();
        }
        if (salud == saludMaxima) {
            throw new IllegalArgumentException("Tu salud ya está completa.");
        }
        String mensaje = item.usarItem();
        salud = Math.min(saludMaxima, salud + item.getPoder());
        if (item.getCantidad() == 0) {
            inventario.eliminarItem(item);
        }
        return mensaje;
    }

    public int recibirDanio(int danio) {
        int real = Math.min(salud, Math.max(0, danio));
        salud -= real;
        return real;
    }
}
