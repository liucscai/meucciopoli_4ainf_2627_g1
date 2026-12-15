package com.mycompany.mainmonopoly;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class FinestraCarte extends JDialog {

    // Costruttore 1: mostra una semplice lista di carte (es. "Tutte le carte")
    public FinestraCarte(JFrame parent, String titolo, List<CartaProprieta> carte) {
        this(parent, titolo, carte, null, null, null);
    }

    // Costruttore 2: mostra le carte possedute dal giocatore + opzione per comprare la casella attuale
    public FinestraCarte(JFrame parent, String titolo, List<CartaProprieta> carte,
                         Giocatore giocatore, Casella casellaAttuale, CartaProprieta cartaCasellaAttuale) {
        super(parent, titolo, true);
        setSize(960, 680);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        // Se viene passato un giocatore, mostra in alto una barra per acquistare la proprietà su cui si trova
        if (giocatore != null && casellaAttuale != null) {
            JPanel barraAcquisto = new JPanel(new BorderLayout(10, 10));
            barraAcquisto.setBackground(new Color(35, 45, 38));
            barraAcquisto.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

            JLabel lblStato = new JLabel();
            lblStato.setForeground(Color.WHITE);
            lblStato.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
            barraAcquisto.add(lblStato, BorderLayout.CENTER);

            if (cartaCasellaAttuale != null && casellaAttuale.getProprietario() == null) {
                lblStato.setText("Sei su " + casellaAttuale.getNome() + " (Libera - Prezzo: € " + cartaCasellaAttuale.getPrezzo() + ") | Tuo saldo: € " + giocatore.getSoldi());
                JButton btnCompra = new JButton("Compra " + cartaCasellaAttuale.getNome() + " (€ " + cartaCasellaAttuale.getPrezzo() + ")");
                btnCompra.setFont(new Font("Trebuchet MS", Font.BOLD, 13));

                btnCompra.addActionListener(e -> {
                    if (giocatore.getSoldi() >= cartaCasellaAttuale.getPrezzo()) {
                        giocatore.setSoldi(giocatore.getSoldi() - cartaCasellaAttuale.getPrezzo());
                        casellaAttuale.setProprietario(giocatore);
                        giocatore.aggiungiCarta(cartaCasellaAttuale);
                        JOptionPane.showMessageDialog(this, "Hai acquistato " + cartaCasellaAttuale.getNome() + "!");
                        dispose(); // Chiude per aggiornare tabellone e saldo
                    } else {
                        JOptionPane.showMessageDialog(this, "Non hai abbastanza soldi!", "Saldo insufficiente", JOptionPane.WARNING_MESSAGE);
                    }
                });
                barraAcquisto.add(btnCompra, BorderLayout.EAST);
            } else if (casellaAttuale.getProprietario() != null) {
                lblStato.setText("Sei su " + casellaAttuale.getNome() + " (Proprietà di " + casellaAttuale.getProprietario().getNome() + ")");
            } else {
                lblStato.setText("Sei su " + casellaAttuale.getNome() + " (Non acquistabile)");
            }

            add(barraAcquisto, BorderLayout.NORTH);
        }

        // Griglia di 4 colonne per mostrare le carte affiancate
        JPanel griglia = new JPanel(new GridLayout(0, 4, 16, 16));
        griglia.setBackground(new Color(45, 55, 48));
        griglia.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        if (carte.isEmpty()) {
            JLabel vuota = new JLabel("Nessuna carta posseduta al momento.", SwingConstants.CENTER);
            vuota.setForeground(Color.WHITE);
            vuota.setFont(new Font("Trebuchet MS", Font.BOLD, 16));
            add(vuota, BorderLayout.CENTER);
            return;
        }

        for (CartaProprieta carta : carte) {
            griglia.add(new PannelloSingolaCarta(carta));
        }

        JScrollPane scrollPane = new JScrollPane(griglia);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }

    // Pannello grafico che disegna la singola scheda contratto
    private static class PannelloSingolaCarta extends JPanel {
        private final CartaProprieta carta;

        public PannelloSingolaCarta(CartaProprieta carta) {
            this.carta = carta;
            setPreferredSize(new Dimension(210, 315));
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(Color.WHITE);
            g2.fillRect(0, 0, w, h);

            g2.setColor(new Color(40, 40, 40));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRect(5, 5, w - 10, h - 10);

            int headerX = 11;
            int headerY = 11;
            int headerW = w - 22;
            int headerH = 52;

            g2.setColor(carta.getColore());
            g2.fillRect(headerX, headerY, headerW, headerH);
            g2.setColor(new Color(40, 40, 40));
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRect(headerX, headerY, headerW, headerH);

            boolean sfondoChiaro = carta.getColore().equals(new Color(254, 242, 0))
                                || carta.getColore().equals(new Color(135, 206, 250));
            g2.setColor(sfondoChiaro ? Color.BLACK : Color.WHITE);

            g2.setFont(new Font("Arial", Font.BOLD, 9));
            disegnaCentrato(g2, "CONTRATTO", w, headerY + 16);

            int fontNome = 13;
            g2.setFont(new Font("Arial", Font.BOLD, fontNome));
            while (g2.getFontMetrics().stringWidth(carta.getNome().toUpperCase()) > headerW - 10 && fontNome > 8) {
                fontNome--;
                g2.setFont(new Font("Arial", Font.BOLD, fontNome));
            }
            disegnaCentrato(g2, carta.getNome().toUpperCase(), w, headerY + 38);

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            disegnaCentrato(g2, "Prezzo: € " + carta.getPrezzo(), w, 84);

            g2.setColor(new Color(200, 200, 200));
            g2.setStroke(new BasicStroke(1f));
            g2.drawLine(18, 92, w - 18, 92);

            g2.setColor(Color.BLACK);
            int y = 112;
            if (carta.getTipo() == CartaProprieta.TipoCarta.TERRENO) {
                int[] r = carta.getRendite();
                g2.setFont(new Font("Arial", Font.BOLD, 11));
                disegnaCentrato(g2, "RENDITA solo terreno € " + r[0], w, y);
                y += 20;

                g2.setFont(new Font("Arial", Font.PLAIN, 11));
                String[] etichette = {"Con 1 Casa", "Con 2 Case", "Con 3 Case", "Con 4 Case"};
                for (int i = 0; i < 4; i++) {
                    disegnaRigaTabella(g2, etichette[i], "€ " + r[i + 1], w, y);
                    y += 17;
                }

                g2.setFont(new Font("Arial", Font.BOLD, 11));
                disegnaRigaTabella(g2, "Con ALBERGO", "€ " + r[5], w, y);
                y += 25;

                g2.setFont(new Font("Arial", Font.BOLD, 11));
                disegnaCentrato(g2, "Costo di ogni Casa: € " + carta.getCostoCasa(), w, y);
                y += 16;
                disegnaCentrato(g2, "Albergo: € " + carta.getCostoCasa() + " + 4 case", w, y);

            } else if (carta.getTipo() == CartaProprieta.TipoCarta.STAZIONE) {
                int[] r = carta.getRendite();
                g2.setFont(new Font("Arial", Font.PLAIN, 11));
                String[] etichette = {"Rendita 1 Stazione", "Con 2 Stazioni", "Con 3 Stazioni", "Con 4 Stazioni"};
                for (int i = 0; i < 4; i++) {
                    disegnaRigaTabella(g2, etichette[i], "€ " + r[i], w, y + 8);
                    y += 23;
                }
            } else {
                g2.setFont(new Font("Arial", Font.PLAIN, 10));
                disegnaCentrato(g2, "Se si possiede 1 Società:", w, y + 10);
                g2.setFont(new Font("Arial", Font.BOLD, 11));
                disegnaCentrato(g2, "4 volte il punteggio dei dadi", w, y + 26);

                g2.setFont(new Font("Arial", Font.PLAIN, 10));
                disegnaCentrato(g2, "Se si possiedono 2 Società:", w, y + 54);
                g2.setFont(new Font("Arial", Font.BOLD, 11));
                disegnaCentrato(g2, "10 volte il punteggio dei dadi", w, y + 70);
            }

            g2.setColor(new Color(200, 200, 200));
            g2.drawLine(18, h - 32, w - 18, h - 32);

            g2.setColor(new Color(70, 70, 70));
            g2.setFont(new Font("Arial", Font.ITALIC, 11));
            disegnaCentrato(g2, "Valore Ipotecario: € " + carta.getIpoteca(), w, h - 16);
        }

        private void disegnaCentrato(Graphics2D g2, String testo, int larghezza, int y) {
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(testo, (larghezza - fm.stringWidth(testo)) / 2, y);
        }

        private void disegnaRigaTabella(Graphics2D g2, String sinistra, String destra, int larghezza, int y) {
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(sinistra, 20, y);
            g2.drawString(destra, larghezza - 20 - fm.stringWidth(destra), y);
        }
    }
}