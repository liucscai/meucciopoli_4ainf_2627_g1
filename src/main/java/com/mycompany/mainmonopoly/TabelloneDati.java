package com.mycompany.mainmonopoly;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class TabelloneDati {
    private final List<Casella> caselle = new ArrayList<>();

    public TabelloneDati() {
        String[] nomi = {
            "VIA!", "Vicolo Corto", "Probabilità", "Vicolo Stretto", "Tassa Patrim.",
            "Stazione Sud", "Bastioni Gran Sasso", "Imprevisti", "Viale Monterosa", "Viale Vesuvio",
            "PRIGIONE", "Via Accademia", "Società Elettrica", "Corso Ateneo", "Piazza Università",
            "Stazione Ovest", "Via Verdi", "Probabilità", "Corso Raffaello", "Piazza Dante",
            "PARCHEGGIO", "Via Marco Polo", "Imprevisti", "Corso Magellano", "Largo Colombo",
            "Stazione Nord", "Viale Costantino", "Viale Traiano", "Acqua Potabile", "Piazza G. Cesare",
            "IN PRIGIONE", "Via Roma", "Corso Impero", "Probabilità", "Largo Augusto",
            "Stazione Est", "Imprevisti", "Viale dei Giardini", "Tassa di Lusso", "Parco della Vittoria"
        };

        String[] prezziTesto = {
            "", "€ 60", "", "€ 60", "Paga € 200",
            "€ 200", "€ 100", "", "€ 100", "€ 120",
            "", "€ 140", "€ 150", "€ 140", "€ 160",
            "€ 200", "€ 180", "", "€ 180", "€ 200",
            "", "€ 220", "", "€ 220", "€ 240",
            "€ 200", "€ 260", "€ 260", "€ 150", "€ 280",
            "", "€ 300", "€ 300", "", "€ 320",
            "€ 200", "", "€ 350", "Paga € 100", "€ 400"
        };

        int[] prezziNumerici = {
            0, 60, 0, 60, 200,
            200, 100, 0, 100, 120,
            0, 140, 150, 140, 160,
            200, 180, 0, 180, 200,
            0, 220, 0, 220, 240,
            200, 260, 260, 150, 280,
            0, 300, 300, 0, 320,
            200, 0, 350, 100, 400
        };

        Color[] colori = {
            null, new Color(139, 69, 19), null, new Color(139, 69, 19), null,
            null, new Color(135, 206, 250), null, new Color(135, 206, 250), new Color(135, 206, 250),
            null, new Color(218, 50, 135), null, new Color(218, 50, 135), new Color(218, 50, 135),
            null, new Color(245, 130, 32), null, new Color(245, 130, 32), new Color(245, 130, 32),
            null, new Color(227, 27, 35), null, new Color(227, 27, 35), new Color(227, 27, 35),
            null, new Color(254, 242, 0), new Color(254, 242, 0), null, new Color(254, 242, 0),
            null, new Color(0, 166, 81), new Color(0, 166, 81), null, new Color(0, 166, 81),
            null, null, new Color(0, 114, 188), null, new Color(0, 114, 188)
        };

        for (int i = 0; i < nomi.length; i++) {
            caselle.add(new Casella(i, nomi[i], prezziTesto[i], prezziNumerici[i], colori[i]));
        }
    }

    public List<Casella> getTutteLeCaselle() { return caselle; }
    public Casella getCasella(int indice) { return caselle.get(indice % caselle.size()); }
    public int getNumeroCaselle() { return caselle.size(); }
}