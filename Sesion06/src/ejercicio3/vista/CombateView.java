package ejercicio3.vista;

import ejercicio2.modelo.Item;
import ejercicio3.modelo.Enemigo;
import ejercicio3.modelo.Jugador;
import java.util.List;
import java.util.Scanner;

/** Vista del combate: muestra el estado y los mensajes. */
public class CombateView {
    private final Scanner scanner = new Scanner(System.in);

    public void mostrarEstado(int turno, Jugador j, List<Enemigo> enemigos) {
        String arma = j.getEquipado() == null ? "sin arma" : j.getEquipado().getNombre();
        System.out.println("\n===== TURNO " + turno + " =====");
        System.out.println(j.getNombre() + " (nivel " + j.getNivel() + ")  salud " + j.getSalud() + "/"
                + j.getSaludMaxima() + "  arma: " + arma);
        for (int i = 0; i < enemigos.size(); i++) {
            Enemigo e = enemigos.get(i);
            System.out.println("  " + (i + 1) + ") " + e.getNombre() + " [" + e.getTipo() + ", nivel " + e.getNivel()
                    + "]  " + (e.estaVivo() ? "salud " + e.getSalud() : "derrotado"));
        }
    }

    public String pedirAccion() {
        System.out.println("1. Atacar  2. Usar objeto  3. Ver inventario  4. Huir");
        return leer("Acción: ");
    }

    public String leer(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public void mostrarInventario(List<Item> items) {
        if (items.isEmpty()) {
            mostrarMensaje("El inventario está vacío.");
            return;
        }
        items.forEach(i -> System.out.println("  " + i + " poder " + i.getPoder()));
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
