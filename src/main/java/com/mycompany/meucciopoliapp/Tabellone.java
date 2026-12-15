package com.mycompany.meucciopoliapp;

public class Tabellone {
    
   protected Casella[] tabellone = new Casella[40];
   Carte[] carte = new Carte[32];
   Dadi dadi = new Dadi();
   
   public Tabellone()
   {
        tabellone[0]  = new CasellaSpeciale("Via!", 1);
        tabellone[1]  = new LuogoConCase("Vicolo Corto", 2, 60, 2, 1, false, 50, 0);
        tabellone[2]  = new CasellaSpeciale("Probabilità", 3);
        tabellone[3]  = new LuogoConCase("Vicolo Stretto", 4, 60, 4, 1, false, 50, 0);
        tabellone[4]  = new CasellaSpeciale("Tassa Patrimoniale", 5);
        tabellone[5]  = new Luogo("Stazione Sud", 6, 200, 25, 1, false);
        tabellone[6]  = new LuogoConCase("Bastioni Gran Sasso", 7, 100, 6, 1, false, 50, 0);
        tabellone[7]  = new CasellaSpeciale("Imprevisti", 8);
        tabellone[8]  = new LuogoConCase("Viale Monterosa", 9, 100, 6, 1, false, 50, 0);
        tabellone[9]  = new LuogoConCase("Viale Vesuvio", 10, 120, 8, 1, false, 50, 0);

       
        tabellone[10] = new CasellaSpeciale("Prigione / Transito", 11);
        tabellone[11] = new LuogoConCase("Via Accademia", 12, 140, 10, 1, false, 100, 0);
        tabellone[12] = new Luogo("Società Elettrica", 13, 150, 10, 1, false);
        tabellone[13] = new LuogoConCase("Corso Ateneo", 14, 140, 10, 1, false, 100, 0);
        tabellone[14] = new LuogoConCase("Piazza Università", 15, 160, 12, 1, false, 100, 0);
        tabellone[15] = new Luogo("Stazione Ovest", 16, 200, 25, 1, false);
        tabellone[16] = new LuogoConCase("Via Verdi", 17, 180, 14, 1, false, 100, 0);
        tabellone[17] = new CasellaSpeciale("Probabilità", 18);
        tabellone[18] = new LuogoConCase("Corso Raffaello", 19, 180, 14, 1, false, 100, 0);
        tabellone[19] = new LuogoConCase("Piazza Dante", 20, 200, 16, 1, false, 100, 0);

        
        tabellone[20] = new CasellaSpeciale("Parcheggio Gratuito", 21);
        tabellone[21] = new LuogoConCase("Via Marco Polo", 22, 220, 18, 1, false, 150, 0);
        tabellone[22] = new CasellaSpeciale("Imprevisti", 23);
        tabellone[23] = new LuogoConCase("Corso Magellano", 24, 220, 18, 1, false, 150, 0);
        tabellone[24] = new LuogoConCase("Largo Colombo", 25, 240, 20, 1, false, 150, 0);
        tabellone[25] = new Luogo("Stazione Nord", 26, 200, 25, 1, false);
        tabellone[26] = new LuogoConCase("Viale Costantino", 27, 260, 22, 1, false, 150, 0);
        tabellone[27] = new LuogoConCase("Viale Traiano", 28, 260, 22, 1, false, 150, 0);
        tabellone[28] = new Luogo("Società Acqua Potabile", 29, 150, 10, 1, false);
        tabellone[29] = new LuogoConCase("Piazza Giulio Cesare", 30, 280, 24, 1, false, 150, 0);

        
        tabellone[30] = new CasellaSpeciale("In Prigione! (Vigile)", 31);
        tabellone[31] = new LuogoConCase("Via Roma", 32, 300, 26, 1, false, 200, 0);
        tabellone[32] = new LuogoConCase("Corso Impero", 33, 300, 26, 1, false, 200, 0);
        tabellone[33] = new CasellaSpeciale("Probabilità", 34);
        tabellone[34] = new LuogoConCase("Largo Augusto", 35, 320, 28, 1, false, 200, 0);
        tabellone[35] = new Luogo("Stazione Est", 36, 200, 25, 1, false);
        tabellone[36] = new CasellaSpeciale("Imprevisti", 37);
        tabellone[37] = new LuogoConCase("Viale dei Giardini", 38, 350, 35, 1, false, 200, 0);
        tabellone[38] = new CasellaSpeciale("Tassa di Lusso", 39);
        tabellone[39] = new LuogoConCase("Parco della Vittoria", 40, 400, 50, 1, false, 200, 0);
   }   
}
