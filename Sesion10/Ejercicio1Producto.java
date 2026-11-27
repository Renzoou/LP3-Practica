import javax.swing.*;
import java.awt.*;

// Ejercicio 1: gestion de un producto con binding manual
public class Ejercicio1Producto {
    static class Producto {
        private String nombre = "", categoria = "";
        private double precio;
        private int cantidadStock;
        String getNombre() { return nombre; }
        void setNombre(String nombre) { this.nombre = nombre; }
        double getPrecio() { return precio; }
        void setPrecio(double precio) { this.precio = precio; }
        int getCantidadStock() { return cantidadStock; }
        void setCantidadStock(int cantidadStock) { this.cantidadStock = cantidadStock; }
        String getCategoria() { return categoria; }
        void setCategoria(String categoria) { this.categoria = categoria; }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Producto producto = new Producto();
            JFrame ventana = new JFrame("Gestion de producto");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JTextField nombre = new JTextField(15), precio = new JTextField(15),
                       stock = new JTextField(15), categoria = new JTextField(15);
            JButton boton = new JButton("Actualizar Producto");
            JLabel info = new JLabel("Sin datos registrados");
            info.setBorder(BorderFactory.createTitledBorder("Informacion del producto"));

            boton.addActionListener(e -> {
                try {
                    if (nombre.getText().isBlank() || categoria.getText().isBlank())
                        throw new IllegalArgumentException("Complete el nombre y la categoria.");
                    double p = Double.parseDouble(precio.getText().trim().replace(',', '.'));
                    int s = Integer.parseInt(stock.getText().trim());
                    if (!(p >= 0) || Double.isInfinite(p) || s < 0)
                        throw new IllegalArgumentException("Precio y stock no pueden ser negativos.");
                    // el modelo cambia solo si todos los datos son validos
                    producto.setNombre(nombre.getText().trim());
                    producto.setPrecio(p);
                    producto.setCantidadStock(s);
                    producto.setCategoria(categoria.getText().trim());
                    info.setText(String.format("<html>Nombre: %s<br>Precio: S/ %.2f<br>Stock: %d unidades<br>Categoria: %s</html>",
                            seguro(producto.getNombre()), producto.getPrecio(),
                            producto.getCantidadStock(), seguro(producto.getCategoria())));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ventana, "Precio y stock deben ser numeros (stock entero).");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(ventana, ex.getMessage());
                }
            });

            JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
            formulario.add(new JLabel("Nombre:"));            formulario.add(nombre);
            formulario.add(new JLabel("Precio (S/):"));       formulario.add(precio);
            formulario.add(new JLabel("Cantidad en stock:")); formulario.add(stock);
            formulario.add(new JLabel("Categoria:"));         formulario.add(categoria);
            formulario.add(new JLabel());                     formulario.add(boton);

            JPanel panel = new JPanel(new BorderLayout(0, 12));
            panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            panel.add(formulario, BorderLayout.NORTH);
            panel.add(info, BorderLayout.CENTER);
            ventana.add(panel);
            ventana.setSize(400, 340);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }

    static String seguro(String t) { return t.replace("&", "&amp;").replace("<", "&lt;"); }
}
