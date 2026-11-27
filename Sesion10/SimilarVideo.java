import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;
import javax.swing.*;
import java.awt.BorderLayout;
import java.io.File;

// Reproductor de video con controles Swing y libreria externa JavaFX
public class SimilarVideo {
    private static MediaPlayer reproductor;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Reproductor de video");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JFXPanel panel = new JFXPanel();
            JButton play = new JButton("Reproducir"), pausa = new JButton("Pausa"), parar = new JButton("Detener");
            JSlider volumen = new JSlider(0, 100, 70);
            JLabel tiempo = new JLabel("0 s");

            play.addActionListener(e -> enFx(() -> reproductor.play()));
            pausa.addActionListener(e -> enFx(() -> reproductor.pause()));
            parar.addActionListener(e -> enFx(() -> reproductor.stop()));
            volumen.addChangeListener(e -> {
                double v = volumen.getValue() / 100.0;
                enFx(() -> reproductor.setVolume(v));
            });

            JPanel controles = new JPanel();
            controles.add(play); controles.add(pausa); controles.add(parar);
            controles.add(new JLabel("Volumen")); controles.add(volumen); controles.add(tiempo);
            ventana.add(panel, BorderLayout.CENTER);
            ventana.add(controles, BorderLayout.SOUTH);
            ventana.setSize(700, 460);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);

            Platform.runLater(() -> {
                Media media = new Media(new File("video.mp4").toURI().toString());
                reproductor = new MediaPlayer(media);
                reproductor.setVolume(0.7);
                reproductor.currentTimeProperty().addListener((obs, antes, ahora) -> {
                    String texto = (int) ahora.toSeconds() + " s";
                    SwingUtilities.invokeLater(() -> tiempo.setText(texto));
                });
                reproductor.setOnEndOfMedia(() -> { reproductor.seek(Duration.ZERO); reproductor.pause(); });
                MediaView vista = new MediaView(reproductor);
                vista.setPreserveRatio(true);
                vista.setFitWidth(640);
                panel.setScene(new Scene(new StackPane(vista)));
            });
        });
    }

    private static void enFx(Runnable accion) {
        Platform.runLater(() -> { if (reproductor != null) accion.run(); });
    }
}
