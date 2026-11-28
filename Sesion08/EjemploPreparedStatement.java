import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Insertar, actualizar, borrar y consultar con parámetros (?)
public class EjemploPreparedStatement {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");
        try (Connection con = DriverManager.getConnection("jdbc:sqlite:practica08.db")) {
            try (Statement st = con.createStatement()) {
                st.execute("DROP TABLE IF EXISTS estudiantes");
                st.execute("CREATE TABLE estudiantes (id INTEGER PRIMARY KEY, nombre TEXT NOT NULL, nota INTEGER)");
            }

            try (PreparedStatement ps = con.prepareStatement("INSERT INTO estudiantes VALUES (?, ?, ?)")) {
                insertar(ps, 5, "Laura", 15);
                insertar(ps, 6, "Diego", 12);
                insertar(ps, 7, "Ana O'Brien", 17);   // la comilla no rompe la sentencia
            }
            mostrar(con, "Registros insertados");

            try (PreparedStatement ps = con.prepareStatement("UPDATE estudiantes SET nota = ? WHERE id = ?")) {
                ps.setInt(1, 19);
                ps.setInt(2, 6);
                System.out.println("\nFilas actualizadas: " + ps.executeUpdate());
            }
            try (PreparedStatement ps = con.prepareStatement("DELETE FROM estudiantes WHERE id = ?")) {
                ps.setInt(1, 5);
                System.out.println("Filas borradas: " + ps.executeUpdate());
            }
            mostrar(con, "Estado final");

            String sql = "SELECT nombre, nota FROM estudiantes WHERE nota >= ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 18);
                System.out.println("\nEstudiantes con nota mayor o igual a 18");
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("  " + rs.getString(1) + " | " + rs.getInt(2));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }

    static void insertar(PreparedStatement ps, int id, String nombre, int nota) throws SQLException {
        ps.setInt(1, id);
        ps.setString(2, nombre);
        ps.setInt(3, nota);
        ps.executeUpdate();
    }

    static void mostrar(Connection con, String titulo) throws SQLException {
        System.out.println("\n" + titulo);
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM estudiantes ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println("  " + rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3));
            }
        }
    }
}
