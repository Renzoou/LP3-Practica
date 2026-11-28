import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.NoSuchElementException;
import java.util.Scanner;

// Ejercicios 1 y 2: menú por consola, confirmación con clave y consultas con la gestora
public class MenuProductos {
    private static final String CLAVE = "1234";
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");
        try (Connection con = DriverManager.getConnection("jdbc:sqlite:tienda.db")) {
            preparar(con);
            con.setAutoCommit(false);
            String opcion;
            do {
                System.out.println("\n=== PRODUCTOS ===");
                System.out.println("1. Ingresar\n2. Borrar\n3. Actualizar\n4. Mostrar\n5. Consultar (gestora)\n0. Salir");
                opcion = pedir("Opción: ");
                try {
                    switch (opcion) {
                        case "1" -> ingresar(con);
                        case "2" -> borrar(con);
                        case "3" -> actualizar(con);
                        case "4" -> mostrar(con);
                        case "5" -> consultar(con);
                        case "0" -> System.out.println("Hasta luego.");
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: escriba un número válido.");
                    con.rollback();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    con.rollback();
                } catch (SQLException e) {
                    System.out.println("Error de base de datos: " + e.getMessage());
                    con.rollback();
                }
            } while (!opcion.equals("0"));
            con.rollback(); // no queda nada pendiente
        } catch (SQLException e) {
            System.out.println("No se pudo abrir la base de datos: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada terminada.");
        }
    }

    static String pedir(String texto) {
        System.out.print(texto);
        return teclado.nextLine().trim();
    }

    static void preparar(Connection con) throws SQLException {
        try (Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS productos (id INTEGER PRIMARY KEY, nombre TEXT NOT NULL, "
                    + "precio REAL NOT NULL CHECK(precio > 0), stock INTEGER NOT NULL CHECK(stock >= 0))");
            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM productos")) {
                if (rs.next() && rs.getInt(1) > 0) return;
            }
            st.executeUpdate("INSERT INTO productos VALUES (1,'Teclado',45.5,10), (2,'Mouse',25.0,30), "
                    + "(3,'Monitor',520.0,5), (4,'Parlantes',80.0,8)");
        }
    }

    static double decimal(String texto) {
        return Double.parseDouble(pedir(texto).replace(',', '.'));
    }

    static int entero(String texto) {
        return Integer.parseInt(pedir(texto));
    }

    static void ingresar(Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO productos VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, entero("Id: "));
            String nombre = pedir("Nombre: ");
            if (nombre.isEmpty()) throw new IllegalArgumentException("El nombre es obligatorio.");
            ps.setString(2, nombre);
            ps.setDouble(3, decimal("Precio: "));
            ps.setInt(4, entero("Stock: "));
            confirmar(con, ps.executeUpdate());
        }
    }

    static void borrar(Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM productos WHERE id = ?")) {
            ps.setInt(1, entero("Id a borrar: "));
            confirmar(con, ps.executeUpdate());
        }
    }

    static void actualizar(Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("UPDATE productos SET precio = ?, stock = ? WHERE id = ?")) {
            int id = entero("Id a actualizar: ");
            ps.setDouble(1, decimal("Nuevo precio: "));
            ps.setInt(2, entero("Nuevo stock: "));
            ps.setInt(3, id);
            confirmar(con, ps.executeUpdate());
        }
    }

    // El cambio queda pendiente hasta que la clave decide: commit o rollback
    static void confirmar(Connection con, int filas) throws SQLException {
        if (filas == 0) {
            System.out.println("No existe un producto con ese id. No hay cambios.");
            con.rollback();
            return;
        }
        System.out.println("Filas afectadas: " + filas + " (pendiente de confirmar)");
        if (pedir("Clave para confirmar: ").equals(CLAVE)) {
            con.commit();
            System.out.println("Clave correcta: cambios confirmados (COMMIT).");
        } else {
            con.rollback();
            System.out.println("Clave incorrecta: cambios revertidos (ROLLBACK).");
        }
    }

    static void mostrar(Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM productos ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            System.out.println("id | nombre | precio | stock");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getDouble(3) + " | " + rs.getInt(4));
            }
        }
        con.commit();
    }

    static void consultar(Connection con) throws SQLException {
        GestorProductos gestor = new GestorProductos();
        gestor.cargar(con);
        con.commit();

        String texto = pedir("Campos (id,nombre,precio,stock; Enter = todos): ").toLowerCase();
        String[] campos = texto.isEmpty() ? Producto.CAMPOS : texto.split("\\s*,\\s*");
        String condicion = pedir("Campo de la condición (Enter = ninguna): ").toLowerCase();
        String operador = "", valor = "";
        if (!condicion.isEmpty()) {
            operador = pedir("Operador (=, !=, >, <, >=, <=, contiene): ").toLowerCase();
            valor = pedir("Valor: ");
        }
        String orden = pedir("Ordenar por (Enter = sin ordenar): ").toLowerCase();
        boolean descendente = !orden.isEmpty() && pedir("¿Descendente? (s/n): ").equalsIgnoreCase("s");
        String n = pedir("Límite de registros (Enter = todos): ");
        int limite = n.isEmpty() ? 0 : Integer.parseInt(n);

        String[][] filas = gestor.consultar(campos, condicion, operador, valor, orden, descendente, limite);
        System.out.println("\n" + String.join(" | ", campos));
        for (String[] fila : filas) {
            System.out.println(String.join(" | ", fila));
        }
        System.out.println("Registros: " + filas.length);
    }
}
