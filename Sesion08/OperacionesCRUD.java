import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Insertar, recuperar, actualizar y borrar en una tabla de 3 campos
public class OperacionesCRUD {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");                       // 1. registrar el controlador
        try (Connection con = DriverManager.getConnection("jdbc:sqlite:practica08.db"); // 2. conectar
             Statement st = con.createStatement()) {            // 3. crear la sentencia
            System.out.println("Conexión establecida con practica08.db");

            st.execute("DROP TABLE IF EXISTS estudiantes");
            st.execute("CREATE TABLE estudiantes (id INTEGER PRIMARY KEY, nombre TEXT NOT NULL, nota INTEGER)");
            System.out.println("Tabla estudiantes creada");

            st.executeUpdate("INSERT INTO estudiantes VALUES (1, 'Carlos', 14)");
            st.executeUpdate("INSERT INTO estudiantes VALUES (2, 'Betty', 16)");
            st.executeUpdate("INSERT INTO estudiantes VALUES (3, 'Laura', 11)");
            mostrar(st, "Después de INSERTAR");

            int filas = st.executeUpdate("UPDATE estudiantes SET nota = 18 WHERE id = 1");
            mostrar(st, "Después de ACTUALIZAR (" + filas + " fila)");

            filas = st.executeUpdate("DELETE FROM estudiantes WHERE id = 3");
            mostrar(st, "Después de BORRAR (" + filas + " fila)");
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }

    // 4. ejecutar la consulta y recorrer el ResultSet; el paso 5 (cerrar) lo hace try-with-resources
    static void mostrar(Statement st, String titulo) throws SQLException {
        System.out.println("\n" + titulo);
        try (ResultSet rs = st.executeQuery("SELECT id, nombre, nota FROM estudiantes ORDER BY id")) {
            while (rs.next()) {
                System.out.println("  " + rs.getInt("id") + " | " + rs.getString("nombre") + " | " + rs.getInt("nota"));
            }
        }
    }
}
