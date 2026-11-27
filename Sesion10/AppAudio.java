import javax.sound.sampled.*;
import javax.swing.*;
import java.io.File;
import java.io.IOException;

// Reproduccion de un archivo WAV con Clip
public class AppAudio {
    public static void reproducir(String ruta) {
        try {
            AudioInputStream flujo = AudioSystem.getAudioInputStream(new File(ruta));
            Clip clip = AudioSystem.getClip();
            clip.open(flujo);
            clip.addLineListener(e -> { if (e.getType() == LineEvent.Type.STOP) clip.close(); });
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            JOptionPane.showMessageDialog(null, "No se pudo reproducir " + ruta + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Reproduccion de audio");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JButton boton = new JButton("Reproducir audio");
            boton.addActionListener(e -> reproducir("muestra.wav"));
            ventana.add(boton);
            ventana.setSize(300, 150);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
