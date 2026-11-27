import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;

// Ejercicio 3: reproductor de efectos de sonido
public class Ejercicio3Efectos {
    static Clip cargar(String archivo) {
        try (AudioInputStream flujo = AudioSystem.getAudioInputStream(new File(archivo))) {
            Clip clip = AudioSystem.getClip();
            clip.open(flujo);
            return clip;
        } catch (Exception e) {
            System.out.println("No se pudo cargar " + archivo + ": " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Efectos de sonido");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            String[][] efectos = {{"Aplausos", "aplausos.wav"}, {"Campana", "campana.wav"}, {"Explosion", "explosion.wav"}};
            JLabel estado = new JLabel("Elija un efecto", SwingConstants.CENTER);
            JPanel botones = new JPanel(new GridLayout(1, 3, 10, 10));
            botones.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

            for (String[] efecto : efectos) {
                Clip clip = cargar(efecto[1]);
                JButton boton = new JButton(efecto[0]);
                boton.addActionListener(e -> {
                    if (clip == null) {
                        estado.setText("No se encontro " + efecto[1]);
                        return;
                    }
                    clip.stop();
                    clip.setFramePosition(0);   // vuelve al inicio
                    clip.start();
                    estado.setText("Reproduciendo: " + efecto[0]);
                });
                botones.add(boton);
            }
            ventana.add(botones, BorderLayout.CENTER);
            ventana.add(estado, BorderLayout.SOUTH);
            ventana.setSize(420, 170);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
