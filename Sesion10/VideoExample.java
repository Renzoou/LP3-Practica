import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javax.swing.*;
import java.io.File;

// Video MP4 dentro de Swing usando la libreria JavaFX
public class VideoExample {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Reproduccion de video");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(660, 420);
            JFXPanel panel = new JFXPanel();      // puente entre Swing y JavaFX
            ventana.add(panel);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);

            Platform.runLater(() -> {             // hilo de JavaFX
                File archivo = new File("video.mp4");
                Media media = new Media(archivo.toURI().toString());
                MediaPlayer reproductor = new MediaPlayer(media);
                MediaView vista = new MediaView(reproductor);
                vista.setPreserveRatio(true);
                vista.setFitWidth(640);
                panel.setScene(new Scene(new StackPane(vista)));
                reproductor.play();
            });
        });
    }
}
