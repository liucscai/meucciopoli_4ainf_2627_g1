
package com.mycompany.meucciopoliapp;

public class LuogoConCase extends Luogo {
    protected int prezzoCase;
    protected int nCase;
    protected int moltiplicatore;
    
    public LuogoConCase()
    {
        super();
        prezzoCase = -1;
        nCase = -1;
    }    
    public LuogoConCase(String nome, int posizione, int prezzoLuogo, int affitto, int moltiplicatore, boolean acquistato, int prezzoCase, int nCase)
    {
        super(nome, posizione, prezzoLuogo, affitto, moltiplicatore, acquistato);
        this.prezzoCase = prezzoCase;
        this.nCase = nCase;
    } 
    public void acquistaCase(Player giocatore) {
        for (int i = 0; i < giocatore.proprieta.length; i++) {
            if (giocatore.proprieta[i] == posizione) {
                if (giocatore.portafoglio >= prezzoCase) {
                    nCase++;
                    giocatore.portafoglio -= prezzoCase;
                    applicaMoltiplicatore();
                    break;
                }
            }
        }
        System.out.println("Non puoi acquistare case");
    }
    public void applicaMoltiplicatore() {
        moltiplicatore *= nCase;
    }
    public void applicaAffitto(Player[] giocatori) {
        affitto *= moltiplicatore; //da riguardare
        if (acquistato == true) {
            for (int i = 0; i < giocatori.length; i++) {
                for (int j = 0; j < giocatori[i].proprieta.length; j++) {
                    if (giocatori[i].posizione == posizione && giocatori[i].proprieta[j] != posizione) {
                        giocatori[i].portafoglio -= affitto;
                    }
                }
            }
        }
    
}
}
