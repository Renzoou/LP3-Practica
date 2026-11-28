package ejercicio3;

import ejercicio2.modelo.InventarioModel;
import ejercicio2.modelo.Item;
import ejercicio3.controlador.CombateController;
import ejercicio3.modelo.Enemigo;
import ejercicio3.modelo.Jugador;
import ejercicio3.vista.CombateView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Punto de entrada del combate. Con un número como argumento se repite la misma partida. */
public class Main {
    public static void main(String[] args) {
        InventarioModel inventario = new InventarioModel();
        inventario.agregarItem(new Item("Espada", 1, Item.Tipo.ARMA, "Espada de acero", 20));
        inventario.agregarItem(new Item("Daga", 1, Item.Tipo.ARMA, "Daga ligera", 12));
        inventario.agregarItem(new Item("Pocion", 3, Item.Tipo.POCION, "Restaura salud", 35));

        Jugador jugador = new Jugador("Aldo", 150, 3, inventario);
        List<Enemigo> enemigos = new ArrayList<>(List.of(
                new Enemigo("Goblin", 40, 1, "Bestia"),
                new Enemigo("Orco", 60, 2, "Guerrero"),
                new Enemigo("Brujo", 45, 2, "Mago")));

        Random azar = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();
        new CombateController(jugador, enemigos, new CombateView(), azar).iniciar();
    }
}
