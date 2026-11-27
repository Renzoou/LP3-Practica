import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;

// Ejercicio 4: reproducir, pausar y reanudar una pista con Clip
public class Ejercicio4Reproductor {
    private static long posicionPausa = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Clip clip;
            try (AudioInputStream flujo = AudioSystem.getAudioInputStream(new File("musica.wav"))) {
                clip = AudioSystem.getClip();
                clip.open(flujo);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "No se pudo cargar musica.wav: " + e.getMessage());
                return;
            }
            JFrame ventana = new JFrame("Reproductor de musica");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JButton reproducir = new JButton("Reproducir"), pausar = new JButton("Pausar"), reanudar = new JButton("Reanudar");
            JLabel estado = new JLabel("Detenido", SwingConstants.CENTER);
            JProgressBar barra = new JProgressBar(0, 1000);
            barra.setStringPainted(true);
            pausar.setEnabled(false);
            reanudar.setEnabled(false);

            Timer reloj = new Timer(100, null);
            reloj.addActionListener(e -> {
                long pos = clip.getMicrosecondPosition(), total = clip.getMicrosecondLength();
                barra.setValue((int) (pos * 1000 / total));
                barra.setString(pos / 1_000_000 + " s de " + total / 1_000_000 + " s");
                if (clip.getFramePosition() >= clip.getFrameLength()) {   // termino la pista
                    reloj.stop();
                    estado.setText("Finalizado");
                    pausar.setEnabled(false);
                }
            });

            reproducir.addActionListener(e -> {
                clip.stop();
                clip.setMicrosecondPosition(0);      // desde el inicio
                clip.start();
                reloj.start();
                estado.setText("Reproduciendo");
                pausar.setEnabled(true);
                reanudar.setEnabled(false);
            });
            pausar.addActionListener(e -> {
                posicionPausa = clip.getMicrosecondPosition();   // guarda donde se quedo
                clip.stop();
                reloj.stop();
                estado.setText("En pausa en el segundo " + String.format("%.1f", posicionPausa / 1e6));
                pausar.setEnabled(false);
                reanudar.setEnabled(true);
            });
            reanudar.addActionListener(e -> {
                clip.setMicrosecondPosition(posicionPausa);      // continua desde alli
                clip.start();
                reloj.start();
                estado.setText("Reproduciendo");
                pausar.setEnabled(true);
                reanudar.setEnabled(false);
            });

            JPanel botones = new JPanel();
            botones.add(reproducir); botones.add(pausar); botones.add(reanudar);
            JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
            panel.add(botones); panel.add(barra); panel.add(estado);
            ventana.add(panel);
            ventana.setSize(400, 200);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
