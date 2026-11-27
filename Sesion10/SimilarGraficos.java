import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Arc2D;
import java.util.Random;

// Graficos simples (Graphics), avanzados (Graphics2D) y datos interactivos
public class SimilarGraficos {
    static class Paisaje extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, new Color(90, 160, 230), 0, getHeight(), Color.WHITE));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(new Color(90, 170, 90));
            g2.fillRect(0, 240, getWidth(), getHeight() - 240);

            // sol: rayos con rotacion y trazo grueso
            g2.setColor(Color.ORANGE);
            g2.setStroke(new BasicStroke(4));
            for (int i = 0; i < 12; i++) {
                Graphics2D rayo = (Graphics2D) g2.create();
                rayo.rotate(Math.toRadians(i * 30), 390, 70);
                rayo.drawLine(390, 20, 390, 35);
                rayo.dispose();
            }
            g2.fillOval(360, 40, 60, 60);

            // casa con las primitivas de Graphics
            g.setColor(new Color(230, 200, 150));
            g.fillRect(100, 150, 160, 110);
            g.setColor(new Color(170, 60, 50));
            g.fillPolygon(new int[]{85, 180, 275}, new int[]{150, 80, 150}, 3);
            g.setColor(new Color(110, 70, 40));
            g.fillRect(160, 200, 40, 60);
            g.setColor(Color.CYAN);
            g.fillRect(115, 170, 30, 30);
            g.setColor(Color.BLACK);
            g.drawRect(115, 170, 30, 30);
            g.drawLine(130, 170, 130, 200);
            g.drawLine(115, 185, 145, 185);
            g.drawString("Paisaje dibujado con Graphics y Graphics2D", 10, 20);
            g2.dispose();
        }
    }

    static class Pastel extends JPanel {
        private final String[] nombres = {"Enero", "Febrero", "Marzo", "Abril"};
        private final int[] valores = {30, 45, 25, 60};
        private final Color[] colores = {new Color(70, 130, 180), new Color(240, 150, 60),
                                         new Color(90, 170, 90), new Color(190, 80, 130)};
        private int elegido = -1;
        private final Arc2D[] porciones = new Arc2D[4];

        Pastel() {
            setBackground(Color.WHITE);
            setFocusable(true);
            addMouseListener(new MouseAdapter() {      // clic: selecciona una porcion
                @Override
                public void mousePressed(MouseEvent e) {
                    elegido = -1;
                    for (int i = 0; i < porciones.length; i++)
                        if (porciones[i] != null && porciones[i].contains(e.getPoint())) elegido = i;
                    requestFocusInWindow();
                    repaint();
                }
            });
            addKeyListener(new KeyAdapter() {          // flechas: cambian el valor
                @Override
                public void keyPressed(KeyEvent e) {
                    if (elegido < 0) return;
                    if (e.getKeyCode() == KeyEvent.VK_UP) valores[elegido] += 5;
                    if (e.getKeyCode() == KeyEvent.VK_DOWN) valores[elegido] = Math.max(5, valores[elegido] - 5);
                    repaint();
                }
            });
        }

        void aleatorio() {
            Random r = new Random();
            for (int i = 0; i < valores.length; i++) valores[i] = 10 + r.nextInt(80);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            double total = 0, inicio = 90;
            for (int v : valores) total += v;
            for (int i = 0; i < valores.length; i++) {
                double angulo = valores[i] * 360 / total;
                porciones[i] = new Arc2D.Double(30, 50, 220, 220, inicio, angulo, Arc2D.PIE);
                g2.setColor(colores[i]);
                g2.fill(porciones[i]);
                g2.fillRect(285, 90 + i * 30, 16, 16);
                g2.setColor(Color.BLACK);
                g2.drawString(nombres[i] + ": " + valores[i], 310, 103 + i * 30);
                inicio += angulo;
            }
            if (elegido >= 0) {
                g2.setStroke(new BasicStroke(4));
                g2.draw(porciones[elegido]);
                g2.drawString("Seleccionado: " + nombres[elegido] + " (flechas arriba/abajo)", 30, 295);
            }
            g2.drawString("Ventas por mes: haga clic en una porcion", 30, 30);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Graficos con Swing");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            Pastel pastel = new Pastel();
            JButton boton = new JButton("Datos aleatorios");
            boton.addActionListener(e -> pastel.aleatorio());
            JPanel datos = new JPanel(new BorderLayout());
            datos.add(pastel, BorderLayout.CENTER);
            datos.add(boton, BorderLayout.SOUTH);
            JTabbedPane pestanas = new JTabbedPane();
            pestanas.addTab("Dibujo", new Paisaje());
            pestanas.addTab("Datos", datos);
            ventana.add(pestanas);
            ventana.setSize(480, 400);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
