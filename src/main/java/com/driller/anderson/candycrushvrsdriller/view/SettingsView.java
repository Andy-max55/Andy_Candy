package com.driller.anderson.candycrushvrsdriller.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class SettingsView {
    private VBox layout;
    private Slider volumeSlider;
    private Button backButton;
    private Button importButton;

    public SettingsView() {
        this.layout = new VBox(30);
        this.layout.setAlignment(Pos.CENTER);

        // Style du panneau (Sombre avec bordure dorée)
        this.layout.setStyle("-fx-background-color: #1a252f; " +
                "-fx-background-radius: 30; " +
                "-fx-border-color: #f1c40f; " +
                "-fx-border-radius: 30; " +
                "-fx-border-width: 3; " +
                "-fx-padding: 50;");

        // Taille fixe pour faire une "fenêtre" au centre du StackPane
        this.layout.setMaxSize(500, 600);
        this.layout.setVisible(false); // Caché au départ

        Label title = new Label("PARAMÈTRES");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 35));
        title.setTextFill(Color.GOLD);

        // Section Volume
        Label volLabel = new Label("Volume Musique");
        volLabel.setTextFill(Color.WHITE);
        volLabel.setFont(Font.font("Verdana", 18));

        volumeSlider = new Slider(0, 1, 0.5);
        volumeSlider.setMaxWidth(300);

        // Boutons stylisés
        importButton = new Button("IMPORTER MUSIQUE");
        styleButton(importButton, "#27ae60"); // Vert

        backButton = new Button("RETOUR");
        styleButton(backButton, "#e74c3c"); // Rouge

        layout.getChildren().addAll(title, volLabel, volumeSlider, importButton, backButton);
    }

    private void styleButton(Button b, String color) {
        b.setStyle("-fx-background-color: " + color + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 12 40; " +
                "-fx-background-radius: 20; " +
                "-fx-cursor: hand;");
    }

    public VBox getLayout() { return layout; }
    public Slider getVolumeSlider() { return volumeSlider; }
    public Button getBackButton() { return backButton; }
    public Button getImportButton() { return importButton; }
}