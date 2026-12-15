package com.mycompany.mainmonopoly;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MazzoCarteSpeciali {
    private final List<CartaSpeciale> probabilita = new ArrayList<>();
    private final List<CartaSpeciale> imprevisti = new ArrayList<>();

    public MazzoCarteSpeciali() {
        // Carte Probabilità
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SOLDI, "Errore della banca a tuo favore: incassi € 200.", 200));
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SOLDI, "Scade la cedola delle azioni: incassi € 50.", 50));
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SOLDI, "Hai vinto il secondo premio in un concorso di bellezza: incassi € 10.", 10));
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SOLDI, "Pagate la retta ospedaliera: € 100.", -100));
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SOLDI, "Pagate il medico: € 50.", -50));
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SPOSTA, "Avanzate fino al VIA! (Ritirate € 200)", 0));
        probabilita.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.PROBABILITA, CartaSpeciale.TipoEffetto.SPOSTA, "Andate direttamente in Prigione!", 10));

        // Carte Imprevisti
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SOLDI, "La banca vi paga gli interessi del vostro conto: incassate € 50.", 50));
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SOLDI, "Maturano le cedole delle vostre cartelle: incassate € 150.", 150));
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SOLDI, "Multa per eccesso di velocità: pagate € 15.", -15));
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SOLDI, "Avete tutti i vostri stabili da riparare: pagate € 100.", -100));
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SPOSTA, "Andate fino al Parco della Vittoria!", 39));
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SPOSTA, "Andate fino a Via Accademia!", 11));
        imprevisti.add(new CartaSpeciale(CartaSpeciale.TipoMazzo.IMPREVISTI, CartaSpeciale.TipoEffetto.SPOSTA, "Andate direttamente in Prigione!", 10));

        Collections.shuffle(probabilita);
        Collections.shuffle(imprevisti);
    }

    public CartaSpeciale pescaProbabilita() {
        CartaSpeciale carta = probabilita.remove(0);
        probabilita.add(carta); // Rimette in fondo al mazzo
        return carta;
    }

    public CartaSpeciale pescaImprevisti() {
        CartaSpeciale carta = imprevisti.remove(0);
        imprevisti.add(carta); // Rimette in fondo al mazzo
        return carta;
    }

    public void applicaEffetto(CartaSpeciale carta, Giocatore giocatore) {
        if (carta.getEffetto() == CartaSpeciale.TipoEffetto.SOLDI) {
            giocatore.setSoldi(giocatore.getSoldi() + carta.getValore());
        } else if (carta.getEffetto() == CartaSpeciale.TipoEffetto.SPOSTA) {
            int dest = carta.getValore();
            if (dest == 0) {
                giocatore.setSoldi(giocatore.getSoldi() + 200);
            }
            giocatore.setPosizione(dest);
        }
    }
}