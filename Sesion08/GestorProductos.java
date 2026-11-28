import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Guarda los registros en un arreglo de objetos y los consulta solo con Java
public class GestorProductos {
    private Producto[] registros = new Producto[0];

    // único SQL de la clase: copiar la tabla al arreglo
    public void cargar(Connection con) throws SQLException {
        List<Producto> lista = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement("SELECT id, nombre, precio, stock FROM productos ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Producto(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getInt(4)));
            }
        }
        registros = lista.toArray(new Producto[0]);
    }

    /**
     * @param campos         a) campos a mostrar
     * @param campoCondicion b) campo de la condición (vacío = sin condición)
     * @param operador       =, !=, >, <, >=, <= o contiene
     * @param valor          valor con el que se compara
     * @param campoOrden     c) campo para ordenar (vacío = sin ordenar)
     * @param descendente    c) true = de mayor a menor
     * @param limite         d) máximo de registros (0 = todos)
     */
    public String[][] consultar(String[] campos, String campoCondicion, String operador, String valor,
                                String campoOrden, boolean descendente, int limite) {
        for (String c : campos) validarCampo(c);
        if (limite < 0) throw new IllegalArgumentException("El límite no puede ser negativo.");

        // WHERE
        Producto[] resultado = registros.clone();
        if (!campoCondicion.isEmpty()) {
            validarCampo(campoCondicion);
            List<Producto> cumplen = new ArrayList<>();
            for (Producto p : registros) {
                if (cumple(p.valor(campoCondicion), operador, valor)) cumplen.add(p);
            }
            resultado = cumplen.toArray(new Producto[0]);
        }

        // ORDER BY
        if (!campoOrden.isEmpty()) {
            validarCampo(campoOrden);
            Comparator<Producto> orden = (a, b) -> comparar(a.valor(campoOrden), b.valor(campoOrden));
            Arrays.sort(resultado, descendente ? orden.reversed() : orden);
        }

        // LIMIT
        if (limite > 0 && limite < resultado.length) {
            resultado = Arrays.copyOf(resultado, limite);
        }

        // SELECT campos
        String[][] filas = new String[resultado.length][campos.length];
        for (int f = 0; f < resultado.length; f++) {
            for (int c = 0; c < campos.length; c++) {
                filas[f][c] = String.valueOf(resultado[f].valor(campos[c]));
            }
        }
        return filas;
    }

    private static void validarCampo(String campo) {
        if (!Arrays.asList(Producto.CAMPOS).contains(campo)) {
            throw new IllegalArgumentException("No existe el campo " + campo);
        }
    }

    private static boolean cumple(Object dato, String operador, String valor) {
        if (operador.equals("contiene")) {
            return String.valueOf(dato).toLowerCase().contains(valor.toLowerCase());
        }
        int c = dato instanceof Number n
                ? Double.compare(n.doubleValue(), Double.parseDouble(valor))
                : ((String) dato).compareToIgnoreCase(valor);
        return switch (operador) {
            case "=" -> c == 0;
            case "!=" -> c != 0;
            case ">" -> c > 0;
            case "<" -> c < 0;
            case ">=" -> c >= 0;
            case "<=" -> c <= 0;
            default -> throw new IllegalArgumentException("Operador no válido: " + operador);
        };
    }

    private static int comparar(Object a, Object b) {
        if (a instanceof Number x && b instanceof Number y) {
            return Double.compare(x.doubleValue(), y.doubleValue());
        }
        return String.valueOf(a).compareToIgnoreCase(String.valueOf(b));
    }
}
