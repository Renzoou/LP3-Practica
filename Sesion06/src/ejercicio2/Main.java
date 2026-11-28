package ejercicio2;

import ejercicio2.controlador.InventarioController;
import ejercicio2.modelo.InventarioModel;
import ejercicio2.modelo.Item;
import ejercicio2.vista.InventarioView;

/** Punto de entrada del inventario. */
public class Main {
    public static void main(String[] args) {
        InventarioModel modelo = new InventarioModel();
        modelo.agregarItem(new Item("Espada", 1, Item.Tipo.ARMA, "Espada de acero", 20));
        modelo.agregarItem(new Item("Pocion", 3, Item.Tipo.POCION, "Restaura salud", 35));
        new InventarioController(modelo, new InventarioView()).iniciar();
    }
}
