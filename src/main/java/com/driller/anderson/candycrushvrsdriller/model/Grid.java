package com.driller.anderson.candycrushvrsdriller.model;

import java.util.HashSet;
import java.util.Set;


public class Grid {
    public int width = 8;
    public final int height;
    private int score=0;
    private final Candy[][] matrix;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.matrix = new Candy[width][height];

        fillRandom();
    }
    public int getScore(){
        return score;
    }

    private void fillRandom() { // c'est la methode aue j'ai ecrit pour remplir le tableau.
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                CandyType type;
                do {
                    type = CandyType.getRandomType();
                } while (isCreatingMatch(x, y, type));

                matrix[x][y] = new Candy(type);
            }
        }
    }

    public Candy getCandy(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return null;

        }
        return matrix[x][y];
    }

    public boolean swap(int x1, int y1, int x2, int y2) {// pour faire les echanger apres avoir verifier qu'il ne s'agissent pas d'un echange diagonale.

        if (getCandy(x1, y1) == null || getCandy(x2, y2) == null) {
            return false;
        }
        int distance = Math.abs(x1 - x2) + Math.abs(y1 - y2);
        if (distance != 1) {
            System.out.println("Vous ne pouvez déplacer que des bonbons voisins!");
            return false;
        }
        Candy temp = matrix[x1][y1];
        matrix[x1][y1] = matrix[x2][y2];
        matrix[x2][y2] = temp;
        return true;
    }


    private boolean isCreatingMatch(int x, int y, CandyType type) {
        if ((x >= 2)) {
            if (matrix[x - 1][y].type() == type && matrix[x - 2][y].type() == type) {
                return true;
            }
        }
        if ((y >= 2)) {
            if (matrix[x][y - 1].type() == type && matrix[x][y - 2].type() == type) {
                return true;
            }
        }
        return false;

    }

    public Set<Position> findMatches() {
        Set<Position> matches = new HashSet<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width - 2; x++) {
                Candy c1 = matrix[x][y];
                Candy c2 = matrix[x + 1][y];
                Candy c3 = matrix[x + 2][y];
                if (c1 != null && c2 != null && c3 != null) {
                    if (c1.type() == c2.type() && c2.type() == c3.type()) {
                        matches.add(new Position(x, y));
                        matches.add(new Position(x + 1, y));
                        matches.add(new Position(x + 2, y));
                    }
                }

            }

        }
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height - 2; y++) {
                Candy c1 = matrix[x][y];
                Candy c2 = matrix[x][y + 1];
                Candy c3 = matrix[x][y + 2];
                if (c1 != null && c2 != null && c3 != null) {
                    if (c1.type() == c2.type() && c2.type() == c3.type()) {
                        matches.add(new Position(x, y));
                        matches.add(new Position(x, y + 1));
                        matches.add(new Position(x, y + 2));
                    }
                }

            }

        }
        return matches;
    }
    public  void applyGravity() {
        for (int x = 0; x < width; x++) {
            for (int y = height - 2; y >= 0; y--) {
                if (matrix[x][y] != null) {
                    int fallTo = y;
                    while (fallTo + 1 < height && matrix[x][fallTo + 1] == null) {
                        fallTo++;
                    }
                    if (fallTo != y) {
                        matrix[x][fallTo] = matrix[x][y];
                        matrix[x][y] = null;
                    }
                }
            }
        }
    }
        public void refill () {
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    if (matrix[x][y] == null) {
                        matrix[x][y] = new Candy(CandyType.getRandomType());
                    }
                }
            }

        }
        public void handleMatches(){
        Set<Position> matches = findMatches();


        while(!matches.isEmpty()){
            this.score += matches.size()*10;
            for(Position pos : matches){
                matrix[pos.x()][pos.y()]= null;

            }

            applyGravity();

            refill();

            matches= findMatches();



        }
        }
    }

