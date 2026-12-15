package com.mycompany.mainmonopoly;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class CartaProprieta {
    public enum TipoCarta { TERRENO, STAZIONE, SOCIETA }

    private final String nome;
    private final Color colore;
    private final TipoCarta tipo;
    private final int prezzo;
    private final int[] rendite;
    private final int costoCasa;
    private final int ipoteca;

    public CartaProprieta(String nome, Color colore, TipoCarta tipo, int prezzo, int[] rendite, int costoCasa, int ipoteca) {
        this.nome = nome;
        this.colore = colore;
        this.tipo = tipo;
        this.prezzo = prezzo;
        this.rendite = rendite;
        this.costoCasa = costoCasa;
        this.ipoteca = ipoteca;
    }

    public String getNome() { return nome; }
    public Color getColore() { return colore; }
    public TipoCarta getTipo() { return tipo; }
    public int getPrezzo() { return prezzo; }
    public int[] getRendite() { return rendite; }
    public int getCostoCasa() { return costoCasa; }
    public int getIpoteca() { return ipoteca; }

    public static List<CartaProprieta> creaTutteLeCarte() {
        List<CartaProprieta> lista = new ArrayList<>();

        Color marrone = new Color(139, 69, 19);
        Color azzurro = new Color(135, 206, 250);
        Color rosa = new Color(218, 50, 135);
        Color arancione = new Color(245, 130, 32);
        Color rosso = new Color(227, 27, 35);
        Color giallo = new Color(254, 242, 0);
        Color verde = new Color(0, 166, 81);
        Color blu = new Color(0, 114, 188);

        // Marrone
        lista.add(new CartaProprieta("Vicolo Corto", marrone, TipoCarta.TERRENO, 60, new int[]{2, 10, 30, 90, 160, 250}, 50, 30));
        lista.add(new CartaProprieta("Vicolo Stretto", marrone, TipoCarta.TERRENO, 60, new int[]{4, 20, 60, 180, 320, 450}, 50, 30));

        // Azzurro
        lista.add(new CartaProprieta("Bastioni Gran Sasso", azzurro, TipoCarta.TERRENO, 100, new int[]{6, 30, 90, 270, 400, 550}, 50, 50));
        lista.add(new CartaProprieta("Viale Monterosa", azzurro, TipoCarta.TERRENO, 100, new int[]{6, 30, 90, 270, 400, 550}, 50, 50));
        lista.add(new CartaProprieta("Viale Vesuvio", azzurro, TipoCarta.TERRENO, 120, new int[]{8, 40, 100, 300, 450, 600}, 50, 60));

        // Rosa
        lista.add(new CartaProprieta("Via Accademia", rosa, TipoCarta.TERRENO, 140, new int[]{10, 50, 150, 450, 625, 750}, 100, 70));
        lista.add(new CartaProprieta("Corso Ateneo", rosa, TipoCarta.TERRENO, 140, new int[]{10, 50, 150, 450, 625, 750}, 100, 70));
        lista.add(new CartaProprieta("Piazza Università", rosa, TipoCarta.TERRENO, 160, new int[]{12, 60, 180, 500, 700, 900}, 100, 80));

        // Arancione
        lista.add(new CartaProprieta("Via Verdi", arancione, TipoCarta.TERRENO, 180, new int[]{14, 70, 200, 550, 750, 950}, 100, 90));
        lista.add(new CartaProprieta("Corso Raffaello", arancione, TipoCarta.TERRENO, 180, new int[]{14, 70, 200, 550, 750, 950}, 100, 90));
        lista.add(new CartaProprieta("Piazza Dante", arancione, TipoCarta.TERRENO, 200, new int[]{16, 80, 220, 600, 800, 1000}, 100, 100));

        // Rosso
        lista.add(new CartaProprieta("Via Marco Polo", rosso, TipoCarta.TERRENO, 220, new int[]{18, 90, 250, 700, 875, 1050}, 150, 110));
        lista.add(new CartaProprieta("Corso Magellano", rosso, TipoCarta.TERRENO, 220, new int[]{18, 90, 250, 700, 875, 1050}, 150, 110));
        lista.add(new CartaProprieta("Largo Colombo", rosso, TipoCarta.TERRENO, 240, new int[]{20, 100, 300, 750, 925, 1100}, 150, 120));

        // Giallo
        lista.add(new CartaProprieta("Viale Costantino", giallo, TipoCarta.TERRENO, 260, new int[]{22, 110, 330, 800, 975, 1150}, 150, 130));
        lista.add(new CartaProprieta("Viale Traiano", giallo, TipoCarta.TERRENO, 260, new int[]{22, 110, 330, 800, 975, 1150}, 150, 130));
        lista.add(new CartaProprieta("Piazza G. Cesare", giallo, TipoCarta.TERRENO, 280, new int[]{24, 120, 360, 850, 1025, 1200}, 150, 140));

        // Verde
        lista.add(new CartaProprieta("Via Roma", verde, TipoCarta.TERRENO, 300, new int[]{26, 130, 390, 900, 1100, 1275}, 200, 150));
        lista.add(new CartaProprieta("Corso Impero", verde, TipoCarta.TERRENO, 300, new int[]{26, 130, 390, 900, 1100, 1275}, 200, 150));
        lista.add(new CartaProprieta("Largo Augusto", verde, TipoCarta.TERRENO, 320, new int[]{28, 150, 450, 1000, 1200, 1400}, 200, 160));

        // Blu
        lista.add(new CartaProprieta("Viale dei Giardini", blu, TipoCarta.TERRENO, 350, new int[]{35, 175, 500, 1100, 1300, 1500}, 200, 175));
        lista.add(new CartaProprieta("Parco della Vittoria", blu, TipoCarta.TERRENO, 400, new int[]{50, 200, 600, 1400, 1700, 2000}, 200, 200));

        // Stazioni
        lista.add(new CartaProprieta("Stazione Sud", Color.DARK_GRAY, TipoCarta.STAZIONE, 200, new int[]{25, 50, 100, 200}, 0, 100));
        lista.add(new CartaProprieta("Stazione Ovest", Color.DARK_GRAY, TipoCarta.STAZIONE, 200, new int[]{25, 50, 100, 200}, 0, 100));
        lista.add(new CartaProprieta("Stazione Nord", Color.DARK_GRAY, TipoCarta.STAZIONE, 200, new int[]{25, 50, 100, 200}, 0, 100));
        lista.add(new CartaProprieta("Stazione Est", Color.DARK_GRAY, TipoCarta.STAZIONE, 200, new int[]{25, 50, 100, 200}, 0, 100));

        // Società
        lista.add(new CartaProprieta("Società Elettrica", new Color(110, 130, 140), TipoCarta.SOCIETA, 150, new int[]{4, 10}, 0, 75));
        lista.add(new CartaProprieta("Acqua Potabile", new Color(110, 130, 140), TipoCarta.SOCIETA, 150, new int[]{4, 10}, 0, 75));

        return lista;
    }
}