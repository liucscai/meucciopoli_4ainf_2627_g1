package com.mycompany.meucciopoliapp;

public class MeucciopoliApp {

    public static void main(String[] args) {
        
        Player[] giocatori = new Player[2];
        giocatori[0] = new Player("Matteo Iannolino", 200);
        giocatori[1] = new Player("Lorenzo Lorenzetti", 200);
        Tabellone tabellone = new Tabellone();
        giocatori[0].lanciaDadi(giocatori[0]);
        
        
    }
}
