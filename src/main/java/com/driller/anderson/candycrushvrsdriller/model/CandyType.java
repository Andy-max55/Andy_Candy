package com.driller.anderson.candycrushvrsdriller.model;



public enum CandyType{
    RED, BLUE, GREEN,YELLOW,PURPLE,ORANGE;
    public static CandyType getRandomType(){
        return values()[(int) (Math.random() * values().length)];
    }
}

