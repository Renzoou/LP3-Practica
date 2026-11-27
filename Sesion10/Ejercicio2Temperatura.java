import javax.swing.*;
import java.awt.*;

// Ejercicio 2: temperatura semanal en un grafico de lineas
public class Ejercicio2Temperatura {
    static final String[] DIAS = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};

    static class Grafico extends JPanel {
        private double[] datos;

        void setDatos(double[] datos) { this.datos = datos; repaint(); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (datos == null) {
                g2.drawString("Ingrese las temperaturas y presione Mostrar Grafico", 30, 30);
                return;
            }
            double min = datos[0], max = datos[0];
            for (double d : datos) { min = Math.min(min, d); max = Math.max(max, d); }
            min = Math.floor(min) - 2;
            max = Math.ceil(max) + 2;

            int izq = 55, der = 25, arr = 30, aba = 40;
            int ancho = getWidth() - izq - der, alto = getHeight() - arr - aba;

            for (int i = 0; i <= 4; i++) {           // lineas guia y escala
                int y = arr + alto - i * alto / 4;
                g2.setColor(Color.LIGHT_GRAY);
                g2.drawLine(izq, y, izq + ancho, y);
                g2.setColor(Color.BLACK);
                g2.drawString(String.format("%.1f", min + i * (max - min) / 4), 12, y + 4);
            }
            g2.drawLine(izq, arr, izq, arr + alto);
            g2.drawLine(izq, arr + alto, izq + ancho, arr + alto);
            g2.drawString("Temperatura (°C)", 10, 18);

            int[] x = new int[7], y = new int[7];
            for (int i = 0; i < 7; i++) {
                x[i] = izq + 20 + i * (ancho - 40) / 6;
                y[i] = arr + alto - (int) ((datos[i] - min) / (max - min) * alto);
            }
            g2.setColor(new Color(30, 100, 200));
            g2.setStroke(new BasicStroke(3));
            g2.drawPolyline(x, y, 7);                // linea que une los puntos
            for (int i = 0; i < 7; i++) {
                g2.setColor(Color.RED);
                g2.fillOval(x[i] - 5, y[i] - 5, 10, 10);
                g2.setColor(Color.BLACK);
                g2.drawString(String.valueOf(datos[i]), x[i] - 10, y[i] - 10);
                g2.drawString(DIAS[i], x[i] - 10, arr + alto + 20);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Temperatura semanal");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            double[] ejemplo = {22, 23.5, 21, 24, 25, 23, 20.5};
            JTextField[] campos = new JTextField[7];
            JPanel entrada = new JPanel(new GridLayout(2, 7, 5, 5));
            entrada.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
            for (String dia : DIAS) entrada.add(new JLabel(dia, SwingConstants.CENTER));
            for (int i = 0; i < 7; i++) {
                campos[i] = new JTextField(String.valueOf(ejemplo[i]), 4);
                entrada.add(campos[i]);
            }
            Grafico grafico = new Grafico();
            grafico.setBackground(Color.WHITE);
            JButton boton = new JButton("Mostrar Grafico");
            boton.addActionListener(e -> {
                double[] datos = new double[7];
                for (int i = 0; i < 7; i++) {
                    try {
                        datos[i] = Double.parseDouble(campos[i].getText().trim().replace(',', '.'));
                    } catch (NumberFormatException ex) {
                        datos[i] = Double.NaN;
                    }
                    if (!(datos[i] >= -50 && datos[i] <= 60)) {
                        JOptionPane.showMessageDialog(ventana, "Temperatura no valida en " + DIAS[i] + " (de -50 a 60).");
                        return;
                    }
                }
                grafico.setDatos(datos);
            });
            JPanel arriba = new JPanel(new BorderLayout());
            arriba.add(entrada, BorderLayout.CENTER);
            JPanel centro = new JPanel();
            centro.add(boton);
            arriba.add(centro, BorderLayout.SOUTH);
            ventana.add(arriba, BorderLayout.NORTH);
            ventana.add(grafico, BorderLayout.CENTER);
            ventana.setSize(600, 450);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
