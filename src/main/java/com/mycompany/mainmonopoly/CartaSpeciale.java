package com.mycompany.mainmonopoly;

public class CartaSpeciale {
    public enum TipoMazzo { PROBABILITA, IMPREVISTI }
    public enum TipoEffetto { SOLDI, SPOSTA }

    private final TipoMazzo mazzo;
    private final TipoEffetto effetto;
    private final String testo;
    private final int valore; // Importo (€) se SOLDI, oppure indice casella (0..39) se SPOSTA

    public CartaSpeciale(TipoMazzo mazzo, TipoEffetto effetto, String testo, int valore) {
        this.mazzo = mazzo;
        this.effetto = effetto;
        this.testo = testo;
        this.valore = valore;
    }

    public TipoMazzo getMazzo() { return mazzo; }
    public TipoEffetto getEffetto() { return effetto; }
    public String getTesto() { return testo; }
    public int getValore() { return valore; }
}