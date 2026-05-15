package com.driller.anderson.candycrushvrsdriller.view;

import com.driller.anderson.candycrushvrsdriller.model.CandyType;
import com.driller.anderson.candycrushvrsdriller.model.Grid;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


public class GameView {
    private GridPane boite;
    private Grid model;
    public static final int TITLE_SIZE = 60;
    public static final int GAP =8;
    private VBox sideBar;
    private BorderPane mainLayout;
    private Button menuButton;
    private Label scoreLabel;

    public GameView(Grid model) {
        this.model = model;
        this.boite = new GridPane();
        this.mainLayout= new BorderPane();
        this.mainLayout.setStyle("-fx-background-color: #2c3e50;");
        this.boite.setPadding(new Insets(15));
        this.boite.setHgap(GAP);
        this.boite.setVgap(GAP);



        this.boite.setPickOnBounds(true);
        // nouvel ligne pour essayer de centrer
        this.boite.setAlignment(javafx.geometry.Pos.CENTER);

        setupSideBar();
        
        this.mainLayout.setCenter(this.boite);
        this.mainLayout.setRight(this.sideBar);
        render(true);
    }
    public BorderPane getMainLayout(){
        return   mainLayout;
    }
    private void setupSideBar() {
        // 1. LE CONTENEUR VERTICAL
        this.sideBar = new VBox(40); // Plus d'espace entre les éléments
        this.sideBar.setPadding(new Insets(50, 20, 20, 20)); // Marge haute de 50 pour descendre le texte
        this.sideBar.setAlignment(Pos.TOP_CENTER);
        this.sideBar.setStyle("-fx-background-color: #1a252f; -fx-min-width: 250;"); // Bleu encore plus pro

        // 2. LE TITRE "SCORE"
        Label scoreTitle = new Label("SCORE");
        scoreTitle.setFont(Font.font("Verdana", FontWeight.BOLD, 28));
        scoreTitle.setTextFill(Color.GOLD); // Doré pour que ça brille

        // 3. LA VALEUR DU SCORE (ton scoreLabel)
        this.scoreLabel = new Label("0");
        this.scoreLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 50));
        this.scoreLabel.setTextFill(Color.WHITE); // Blanc pur sur fond sombre

        // 4. LE BOUTON MENU (Celui que tu trouvais petit)
        this.menuButton = new Button("MENU");
        this.menuButton.setStyle(
                "-fx-background-color: #e74c3c; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 20px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 15 50 15 50; " + // Padding généreux pour un gros bouton
                        "-fx-background-radius: 30; " +
                        "-fx-cursor: hand;"
        );

        // 5. ON AJOUTE PHYSIQUEMENT LES ÉLÉMENTS DANS LA BARRE
        this.sideBar.getChildren().addAll(scoreTitle, this.scoreLabel, this.menuButton);
    }
    public Button getMenuButton(){
        return menuButton;
    }
    public void updateScore(int currentScore){
        this.scoreLabel.setText(String.valueOf(currentScore));
    }

    public void render(boolean animateTop) {
        boite.getChildren().clear();

        for (int y = 0; y < 8; y++) {

            for (int x = 0; x < 8; x++) {
                CandyType type = model.getCandy(x, y).type();
                Circle bonbonVisuel = new Circle(TITLE_SIZE / 2.0);
                bonbonVisuel.setFill(createCandyPaint(type));


               // ici je mets un peu d'esthetique
                DropShadow ombre = new DropShadow();
                ombre.setRadius(9);
                ombre.setOffsetY(3);
                ombre.setColor(Color.color(0, 0, 0, 0.4));
                bonbonVisuel.setEffect(ombre);
                // ici je vais  faire l'animation

                boite.add(bonbonVisuel, x, y);
                if (y == 0 && animateTop){
                    bonbonVisuel.setTranslateY(-50);
                    javafx.animation.TranslateTransition fall = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(400),bonbonVisuel);
                    fall.setToY(0);
                    fall.play();
                }
            }

        }
    }
    private Paint createCandyPaint (CandyType type){
        Color base = switch (type) {
            case RED -> Color.TOMATO;
            case BLUE -> Color.DODGERBLUE;
            case GREEN -> Color.LIMEGREEN;
            case YELLOW -> Color.GOLD;
            case PURPLE -> Color.MEDIUMPURPLE;
            case ORANGE -> Color.ORANGERED;
        };
        return new RadialGradient(
                0, 0, 0.3, 0.3, 0.7, true, CycleMethod.NO_CYCLE,
                new Stop(0, base.deriveColor(0, 1, 1.5, 1)),
                new Stop(1, base)
        );
    }


    public GridPane getboite() {
        return boite;
    }
}





