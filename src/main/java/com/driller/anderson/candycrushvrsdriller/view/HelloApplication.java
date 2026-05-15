package com.driller.anderson.candycrushvrsdriller.view;

import com.driller.anderson.candycrushvrsdriller.controller.AudioManager;
import com.driller.anderson.candycrushvrsdriller.controller.GameController;
import com.driller.anderson.candycrushvrsdriller.model.Grid;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        // 1. INITIALISATION DU SYSTÈME AUDIO
        AudioManager audio = new AudioManager();
        List<String> maPlaylist = new ArrayList<>();

        // Chemin vers ton dossier de ressources
        String dossierPath = "C:/Users/DELL/Documents/ESSIA/COURS BACHELOR II/JAVA/CandyCrush/CandyCrushVrsDriller/ressources/";
        File file1 = new File(dossierPath + "musique1.mp3");

        if (file1.exists()) {
            maPlaylist.add(file1.toURI().toString());
            System.out.println("Musique par défaut chargée !");
        }

        if (!maPlaylist.isEmpty()) {
            audio.loadPlaylist(maPlaylist);
            audio.playNext();
        }

        // 2. CRÉATION DU MODÈLE ET DES VUES
        Grid cerveau = new Grid(8, 8);
        GameView vueJeu = new GameView(cerveau);
        new GameController(cerveau, vueJeu);

        MenuView menu = new MenuView();
        SettingsView settings = new SettingsView();

        // 3. LE CONTENEUR RACINE (StackPane)
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #2c3e50;");
        root.getChildren().addAll(
                vueJeu.getMainLayout(),
                menu.getLayout(),
                settings.getLayout()
        );

        // 4. LOGIQUE DU BOUTON START
        menu.getPlayButton().setOnAction(e -> {
            FadeTransition fade = new FadeTransition(Duration.millis(600), menu.getLayout());
            fade.setFromValue(1.0);
            fade.setToValue(0.0);
            fade.setOnFinished(event -> menu.getLayout().setVisible(false));
            fade.play();
        });

        // 5. LOGIQUE DES PARAMÈTRES ET DU VOLUME
        menu.getSettingsButton().setOnAction(e -> settings.getLayout().setVisible(true));
        settings.getBackButton().setOnAction(e -> settings.getLayout().setVisible(false));

        settings.getVolumeSlider().valueProperty().addListener((obs, oldVal, newVal) -> {
            audio.setVolume(newVal.doubleValue());
        });

        // 6. LOGIQUE D'IMPORTATION DE MUSIQUE (La touche finale !)
        settings.getImportButton().setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            // On filtre pour ne voir que les fichiers audio
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers MP3", "*.mp3"));
            chooser.setTitle("Choisir une musique pour Candy Driller");

            File selectedFile = chooser.showOpenDialog(stage);

            if (selectedFile != null) {
                List<String> nouvelleMusique = new ArrayList<>();
                nouvelleMusique.add(selectedFile.toURI().toString());
                audio.loadPlaylist(nouvelleMusique);
                audio.playNext();
                System.out.println("Importation réussie : " + selectedFile.getName());
            }
        });

        // 7. LOGIQUE DU BOUTON RETOUR (Dans le jeu)
        vueJeu.getMenuButton().setOnAction(e -> {
            menu.getLayout().setVisible(true);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(600), menu.getLayout());
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        });

        // 8. CONFIGURATION DE LA SCÈNE ET AFFICHAGE
        // Taille augmentée (1050x850) pour éviter que le cadre soit coupé
        Scene scene = new Scene(root, 1050, 850);

        stage.setTitle("Candy Driller - Edition Spéciale");
        stage.setResizable(true);
        stage.setScene(scene);

        // On demande à la fenêtre de s'adapter parfaitement à la scène
        stage.sizeToScene();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}