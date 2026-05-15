package com.driller.anderson.candycrushvrsdriller.controller;

import com.driller.anderson.candycrushvrsdriller.model.Grid;
import com.driller.anderson.candycrushvrsdriller.model.Position;
import com.driller.anderson.candycrushvrsdriller.view.GameView;
import javafx.animation.Interpolatable;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.Node;
import javafx.scene.transform.Scale;
import javafx.util.Duration;


public class GameController {
    private final Grid model;
    private final GameView view;

    private Position firstClick = null;

    public GameController(Grid model, GameView view) {
        this.model = model;
        this.view = view;
        setupEvents();

    }
    private javafx.scene.Node getNodeAT(int x, int y) {
        for(javafx.scene.Node node : view.getboite().getChildren()){
            Integer c= javafx.scene.layout.GridPane.getColumnIndex(node);
            Integer r = javafx.scene.layout.GridPane.getRowIndex(node);

            if((c == null ? 0 : c) == x &&(r == null ? 0:r )==y){
                return node;
            }

        }
        return null;
    }

    private void processTurn(){
        var matches = model.findMatches();
        System.out.println("Debug Nbre de binbin a exploser="+ matches.size());
        if(matches.isEmpty()) return;

        ParallelTransition explosion =new ParallelTransition();
        for ( Position pos : matches){
            javafx.scene.Node node = getNodeAT(pos.x(),pos.y());
            if (node != null){
                javafx.animation.ScaleTransition shrink = new javafx.animation.ScaleTransition(
                        javafx.util.Duration.millis(250),node
                );
            shrink.setToY(0);
            shrink.setToX(0);
            explosion.getChildren().add(shrink);
            }

        }
        SequentialTransition sequence = new SequentialTransition(explosion);
        sequence.setOnFinished(e ->{
            model.handleMatches();
            view.updateScore(model.getScore());
            view.render(true);
            processTurn();
                }
                );
        sequence.play();
    }



    private void setupEvents() { // je pense mme que cette fonction n'est pas assez optimal pour l'instant elle cree encore quelque bug
        view.getboite().setOnMouseClicked(event -> {
            javafx.scene.Node clickedNode = event.getPickResult().getIntersectedNode();
            if(!(clickedNode instanceof  javafx.scene.shape.Circle)) {
                return;}

                Integer xCoord = javafx.scene.layout.GridPane.getColumnIndex(clickedNode);
                Integer yCoord = javafx.scene.layout.GridPane.getRowIndex(clickedNode);
                int x = (xCoord == null) ? 0 : xCoord;
                int y = (yCoord == null) ? 0 : yCoord;
                System.out.println("Clic sur la case :" + x + "," + y);

                // maintenant je cree le pulse quand je clique
                if (firstClick == null) {
                    firstClick = new Position(x, y);
                    javafx.scene.Node node = clickedNode;

                    javafx.animation.ScaleTransition pulse = new javafx.animation.ScaleTransition(
                            javafx.util.Duration.millis(300), node);
                    pulse.setToX(1.2);
                    pulse.setToY(1.2);
                    pulse.setCycleCount(javafx.animation.Animation.INDEFINITE);
                    pulse.setAutoReverse(true);
                    pulse.play();


                    node.setUserData(pulse);

                    System.out.println("1er clic:" + x + "," + y);

                } else {
                    // --- DEUXIÈME CLIC ---
                    int x1 = firstClick.x();
                    int y1 = firstClick.y();
                    int x2 = x;
                    int y2 = y;

                    javafx.scene.Node nodeA = getNodeAT(x1, y1);
                    javafx.scene.Node nodeB = clickedNode; // Le bonbon du 2ème clic

                    // Arrêt de l'animation pulse sur le premier bonbon
                    if (nodeA != null && nodeA.getUserData() instanceof javafx.animation.ScaleTransition pulse) {
                        pulse.stop();
                        nodeA.setScaleX(1.0);
                        nodeA.setScaleY(1.0);
                        nodeA.setUserData(null);
                    }

                    // Tentative d'échange dans le modèle
                    if (model.swap(x1, y1, x2, y2)) {
                        // Calcul de la distance visuelle pour l'animation
                        double diffX = (x2 - x1) * (GameView.TITLE_SIZE + GameView.GAP);
                        double diffY = (y2 - y1) * (GameView.TITLE_SIZE + GameView.GAP);

                        javafx.animation.TranslateTransition moveA = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(250), nodeA);
                        moveA.setByX(diffX);
                        moveA.setByY(diffY);

                        javafx.animation.TranslateTransition moveB = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(250), nodeB);
                        moveB.setByX(-diffX);
                        moveB.setByY(-diffY);

                        javafx.animation.ParallelTransition swapAnim = new javafx.animation.ParallelTransition(moveA, moveB);

                        swapAnim.setOnFinished(e -> {
                            // CRUCIAL : On remet les translations à 0 avant de redessiner
                            nodeA.setTranslateX(0);
                            nodeA.setTranslateY(0);
                            nodeB.setTranslateX(0);
                            nodeB.setTranslateY(0);

                            view.render(false);   // On rafraîchit la vue
                            processTurn();   // On lance la détection des matches
                        });

                        swapAnim.play();
                    }

                    firstClick = null; // On réinitialise pour le prochain coup
                }

        });}}