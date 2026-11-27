import javax.swing.*;
import java.awt.*;

// Visualizacion de datos: grafico de barras
public class AppGraficoBarras extends JPanel {
    private final String[] productos = {"Producto A", "Producto B", "Producto C", "Producto D"};
    private final int[] ventas = {50, 120, 80, 150};

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = 60, espacio = 25, izquierda = 60, abajo = 50, alturaMaxima = 220;
        int maximo = 0;
        for (int v : ventas) maximo = Math.max(maximo, v);
        int base = getHeight() - abajo;

        for (int i = 0; i < ventas.length; i++) {
            int alto = ventas[i] * alturaMaxima / maximo;
            int x = izquierda + 10 + i * (ancho + espacio);
            g2.setColor(new Color(100, 150, 200));
            g2.fillRect(x, base - alto, ancho, alto);
            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(ventas[i]), x + ancho / 3, base - alto - 5);
            g2.drawString(productos[i], x, base + 20);
        }
        g2.drawLine(izquierda, base, izquierda, base - alturaMaxima);
        g2.drawLine(izquierda, base, getWidth() - 15, base);
        g2.drawString("Ventas", 10, base - alturaMaxima);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Grafico de barras");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.add(new AppGraficoBarras());
            ventana.setSize(450, 400);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
