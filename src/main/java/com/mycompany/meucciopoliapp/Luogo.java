package com.mycompany.meucciopoliapp;

public class Luogo extends Casella {

    protected int prezzoLuogo;
    protected int affitto;
    protected int moltiplicatore;
    protected boolean acquistato;
    public Luogo() {
        super();
        prezzoLuogo = -1;
        affitto = -1;
        moltiplicatore = -1;
        acquistato = false;
    }
    public Luogo(String nome, int posizione, int prezzoLuogo, int affitto, int moltiplicatore, boolean acquistato) {
        super(nome, posizione);
        this.prezzoLuogo = prezzoLuogo;
        this.affitto = affitto;
        this.moltiplicatore = 1;
        this.acquistato = false;
    }
    public boolean acquistaLuogo(Player giocatori[]) { //da verificare se leva soldi al player(Da aggiungere controllo possessione luogo
        for (int i = 0; i < giocatori.length; i++) {
            if (giocatori[i].portafoglio >= prezzoLuogo && giocatori[i].posizione == posizione && giocatori[i].rifiuto == false) {
                if (acquistato != true) {
                    if (giocatori[i].aggiungiProprieta(posizione, prezzoLuogo) == true) {
                        System.out.println("Hai acquistato la proprieta " + nome);
                        acquistato = true;
                        return acquistato;
                    }
                    System.out.println("Non puoi acquistare la proprieta " + nome);
                }
            }
        }
        return false;
    }
}

