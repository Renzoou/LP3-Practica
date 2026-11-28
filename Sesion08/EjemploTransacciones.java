import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// setAutoCommit(false), commit() y rollback()
public class EjemploTransacciones {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");
        try (Connection con = DriverManager.getConnection("jdbc:sqlite:practica08.db");
             Statement st = con.createStatement()) {
            st.execute("DROP TABLE IF EXISTS estudiantes");
            st.execute("CREATE TABLE estudiantes (id INTEGER PRIMARY KEY, nombre TEXT NOT NULL, nota INTEGER)");

            con.setAutoCommit(false);   // desde aquí nada se guarda sin commit()

            st.executeUpdate("INSERT INTO estudiantes VALUES (190, 'José', 15)");
            st.executeUpdate("INSERT INTO estudiantes VALUES (191, 'Diana', 18)");
            con.commit();
            mostrar(st, "1) Dos inserciones y COMMIT");

            st.executeUpdate("INSERT INTO estudiantes VALUES (200, 'Andy', 12)");
            mostrar(st, "2) Inserción sin confirmar (visible solo en esta conexión)");
            con.rollback();
            mostrar(st, "3) Después del ROLLBACK");

            try {
                st.executeUpdate("INSERT INTO estudiantes VALUES (201, 'Rosa', 14)");
                st.executeUpdate("INSERT INTO estudiantes VALUES (190, 'Repetido', 10)"); // clave repetida
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                System.out.println("\nError: " + e.getMessage());
            }
            mostrar(st, "4) Tras el error: tampoco se guardó el 201");
            con.commit();   // cierra la transacción de lectura
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }

    static void mostrar(Statement st, String titulo) throws SQLException {
        System.out.println("\n" + titulo);
        try (ResultSet rs = st.executeQuery("SELECT * FROM estudiantes ORDER BY id")) {
            while (rs.next()) {
                System.out.println("  " + rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3));
            }
        }
    }
}
