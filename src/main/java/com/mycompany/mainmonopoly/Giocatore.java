package com.mycompany.mainmonopoly;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Giocatore {
    private final String nome;
    private final Color colorePedina;
    private int posizione;
    private int soldi;
    private final List<CartaProprieta> cartePossedute = new ArrayList<>();

    public Giocatore(String nome, Color colorePedina, int soldiIniziali) {
        this.nome = nome;
        this.colorePedina = colorePedina;
        this.posizione = 0;
        this.soldi = soldiIniziali;
    }

    public void sposta(int passi, int totaleCaselle) {
        this.posizione = (this.posizione + passi) % totaleCaselle;
    }

    public void aggiungiCarta(CartaProprieta carta) {
        cartePossedute.add(carta);
    }

    public List<CartaProprieta> getCartePossedute() {
        return cartePossedute;
    }

    public String getNome() { return nome; }
    public Color getColorePedina() { return colorePedina; }
    public int getPosizione() { return posizione; }
    public void setPosizione(int posizione) { this.posizione = posizione; }
    public int getSoldi() { return soldi; }
    public void setSoldi(int soldi) { this.soldi = soldi; }
}