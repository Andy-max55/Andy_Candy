package com.driller.anderson.candycrushvrsdriller.controller;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AudioManager {
    private MediaPlayer mediaPlayer;
    private List<String> playlist;
    private int currentIndex = 0;

    public AudioManager() {
        this.playlist = new ArrayList<>();
        // Charge tes musiques ici (adapte les noms de fichiers)
        // Exemple : playlist.add("src/main/resources/music1.mp3");
    }
    public void setVolume(double v) {
        if (mediaPlayer != null) mediaPlayer.setVolume(v);
    }

    public void loadPlaylist(List<String> files) {
        this.playlist = files;
    }

    public void playNext() {
        if (playlist.isEmpty()) return;

        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }

        // 1. On crée le chemin vers le fichier
        File file = new File(playlist.get(currentIndex));
        Media media = new Media(file.toURI().toString());

        // 2. On initialise le lecteur
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setVolume(0.5); // Volume à 50%

        // 3. Quand la musique finit, on passe à la suivante automatiquement
        mediaPlayer.setOnEndOfMedia(() -> {
            currentIndex = (currentIndex + 1) % playlist.size();
            playNext();
        });

        mediaPlayer.play();
    }

    public void stop() {
        if (mediaPlayer != null) mediaPlayer.stop();
    }
}