package com.mycompany.mainmonopoly;

import java.awt.Color;
import java.awt.Rectangle;

public class Casella {
    private final int indice;
    private final String nome;
    private final String prezzoTesto;
    private final int prezzoNumerico;
    private final Color colore;
    private Rectangle areaGrafica;

    // Campi semplici per la tua logica
    private Giocatore proprietario = null;
    private int numeroCase = 0; // 0 = nessuna, 1..4 = case, 5 = albergo

    public Casella(int indice, String nome, String prezzoTesto, int prezzoNumerico, Color colore) {
        this.indice = indice;
        this.nome = nome;
        this.prezzoTesto = prezzoTesto;
        this.prezzoNumerico = prezzoNumerico;
        this.colore = colore;
    }

    public int getIndice() { return indice; }
    public String getNome() { return nome; }
    public String getPrezzoTesto() { return prezzoTesto; }
    public int getPrezzoNumerico() { return prezzoNumerico; }
    public Color getColore() { return colore; }

    public boolean isAngolo() {
        return indice == 0 || indice == 10 || indice == 20 || indice == 30;
    }

    public Rectangle getAreaGrafica() { return areaGrafica; }
    public void setAreaGrafica(Rectangle areaGrafica) { this.areaGrafica = areaGrafica; }

    public Giocatore getProprietario() { return proprietario; }
    public void setProprietario(Giocatore proprietario) { this.proprietario = proprietario; }

    public int getNumeroCase() { return numeroCase; }
    public void setNumeroCase(int numeroCase) { this.numeroCase = numeroCase; }
}