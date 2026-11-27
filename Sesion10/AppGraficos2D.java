import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

// Transformaciones con Graphics2D: traslacion, rotacion, escalado y sesgado
public class AppGraficos2D extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        AffineTransform original = g2.getTransform();

        dibujar(g2, Color.GRAY, "Original");

        g2.translate(200, 0);
        dibujar(g2, Color.BLUE, "Traslacion");
        g2.setTransform(original);

        g2.translate(0, 150);
        g2.rotate(Math.toRadians(45), 100, 75);
        dibujar(g2, Color.GREEN, "Rotacion");
        g2.setTransform(original);

        g2.translate(200, 150);
        g2.scale(1.5, 0.5);
        dibujar(g2, Color.ORANGE, "Escalado");
        g2.setTransform(original);

        g2.translate(0, 300);
        g2.shear(0.5, 0);
        dibujar(g2, Color.MAGENTA, "Sesgado");
        g2.dispose();
    }

    private void dibujar(Graphics2D g2, Color color, String texto) {
        g2.setColor(color);
        g2.fillRect(50, 50, 100, 50);
        g2.setColor(Color.BLACK);
        g2.drawString(texto, 55, 45);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Transformaciones con Graphics2D");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.add(new AppGraficos2D());
            ventana.setSize(520, 500);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
