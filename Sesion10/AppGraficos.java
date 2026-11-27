import javax.swing.*;
import java.awt.*;

// Graficos simples con la clase Graphics
public class AppGraficos extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.drawLine(10, 10, 100, 100);
        g.setColor(Color.RED);
        g.drawRect(50, 50, 100, 50);
        g.setColor(Color.GREEN);
        g.drawOval(150, 50, 100, 50);
        g.setColor(Color.ORANGE);
        g.fillOval(200, 150, 50, 50);
        g.setColor(Color.BLACK);
        g.drawString("Ejemplo de graficos en Swing", 10, 220);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Ejemplo de graficos");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.add(new AppGraficos());
            ventana.setSize(400, 300);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
