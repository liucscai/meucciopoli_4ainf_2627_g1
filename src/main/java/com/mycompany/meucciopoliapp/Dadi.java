package com.mycompany.meucciopoliapp;

import java.util.Random;

public class Dadi {

    protected int valore1;
    protected int valore2;
    protected Random random = new Random();

    public void lancioDadi(Player giocatore) {
        valore1 = random.nextInt(6) + 1;
        valore2 = random.nextInt(6) + 1;
        System.out.println("E' uscito il numero " + valore1 + "!");
        System.out.println("E' uscito il numero " + valore2 + "!");
        if(dadiDoppi() == true)
        {
            int contatore = 0;
            for(int i = 0; dadiDoppi() == true; i++)
            {
             contatore++;
             if(contatore == 3)
             {
                 System.out.println("Hai fatto 3 dadi doppi, andrai in presidenza!");
                 giocatore.posizione = 10;
                 giocatore.inPrigione = true;
             }
             System.out.println("Hai fatto dadi doppi! Ritira!");
             lancioDadi(giocatore);          
            }

        }
        
    }

    public boolean dadiDoppi() {
        if (valore1 == valore2) {
            return true;
        } else {
            return false;
        }
    }
    
    

}
