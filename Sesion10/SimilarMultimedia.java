import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

// Galeria: carga imagenes y reproduce un sonido al cambiar
public class SimilarMultimedia extends JPanel {
    private final String[] archivos = {"imagen1.png", "imagen2.png", "imagen3.png"};
    private BufferedImage imagen;
    private int actual = 0;

    SimilarMultimedia() { cargar(); }

    private void cargar() {
        try {
            imagen = ImageIO.read(new File(archivos[actual]));
        } catch (IOException e) {
            imagen = null;
        }
        repaint();
    }

    void mover(int paso) {
        actual = (actual + paso + archivos.length) % archivos.length;
        cargar();
        sonar();
    }

    private void sonar() {
        try {
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File("campana.wav")));
            clip.addLineListener(e -> { if (e.getType() == LineEvent.Type.STOP) clip.close(); });
            clip.start();
        } catch (Exception e) {
            System.out.println("Sin audio: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagen == null) {
            g.drawString("No se encontro " + archivos[actual] + ". Abra la carpeta Sesion10.", 20, 30);
            return;
        }
        g.drawImage(imagen, 0, 0, getWidth(), getHeight() - 25, this);
        g.setColor(Color.BLACK);
        g.drawString("Imagen " + (actual + 1) + " de " + archivos.length + ": " + archivos[actual], 10, getHeight() - 8);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Galeria multimedia");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            SimilarMultimedia galeria = new SimilarMultimedia();
            JButton anterior = new JButton("Anterior"), siguiente = new JButton("Siguiente");
            anterior.addActionListener(e -> galeria.mover(-1));
            siguiente.addActionListener(e -> galeria.mover(1));
            JPanel botones = new JPanel();
            botones.add(anterior);
            botones.add(siguiente);
            ventana.add(galeria, BorderLayout.CENTER);
            ventana.add(botones, BorderLayout.SOUTH);
            ventana.setSize(480, 380);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
