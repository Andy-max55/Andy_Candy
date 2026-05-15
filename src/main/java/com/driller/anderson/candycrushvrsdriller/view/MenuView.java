package com.driller.anderson.candycrushvrsdriller.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.awt.*;

import static javax.swing.plaf.synth.SynthLookAndFeel.getStyle;

public class MenuView {
    private VBox layout;
    private Button playButton;
    private Button settingsButton;

    public MenuView(){
        this.layout =new VBox(40);
        this.layout.setAlignment(Pos.CENTER);
        this.layout.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);");
        this.settingsButton = createStyledButton("PARAMETRES");

        Label title = new Label("CANDY DRILLER");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 60));
        title.setTextFill(Color.GOLD);
        title.setEffect(new Glow (0.8));


        playButton = createStyledButton("COMMENCER");
        Button aboutButton = createStyledButton("A PROPOS");
        Button settingButton = createStyledButton("PARAMETRES");

        layout.getChildren().addAll(title,playButton,aboutButton,settingButton);

    }

    public Button getSettingsButton() {
        return settingsButton;
    }

    private Button createStyledButton(String text){
        Button b= new Button(text);
        b.setStyle(
                "-fx-background-color: #2c3e50; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 18px; " +
                        "-fx-padding: 10 30 10 30; " +
                        "-fx-background-radius: 20; " +
                        "-fx-cursor: hand;"
        );
        b.setOnMouseEntered(e -> b.setStyle(b.getStyle()+"-fx-background-color: #27ae60;"));
        b.setOnMouseExited(e-> b.setStyle(b.getStyle()+"-fx-background-color: #2c3e50;" ));
    return b;
    }

    public VBox getLayout(){
        return layout;
    }

    public Button getPlayButton(){
        return playButton;
    }



}
