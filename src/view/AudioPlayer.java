package view;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * 
 * Main class to handle music and SFX audio.
 *
 */
public class AudioPlayer {
    private MediaPlayer mediaPlayer;

    /**
     * constructor that load main music.
     */
    public AudioPlayer() {
    }

    /**
     * Reproduce an SFX audio clip.
     * 
     * @param path Audio clip path.
     */
    public void playSFX(final String path) {
        new AudioClip(path).play();
    }

    /**
     * Reproduce background music.
     * 
     * @param path Music path.
     */
    public void playMusic(final String path) {
        stopMusic();
        loadTune(path);
        mediaPlayer.play();
    }

    /**
     * method to stop music.
     */
    public void stopMusic() {
        mediaPlayer.stop();
    }

    private void loadTune(final String path) {
        mediaPlayer = new MediaPlayer(new Media(getClass().getResource(path).toExternalForm()));
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
    }
}
