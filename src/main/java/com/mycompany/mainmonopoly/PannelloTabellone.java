package com.mycompany.mainmonopoly;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class PannelloTabellone extends JPanel {
    private final TabelloneDati datiTabellone;
    private List<Giocatore> giocatori = new ArrayList<>();
    private Giocatore giocatoreAttivo;

    public PannelloTabellone(TabelloneDati datiTabellone) {
        this.datiTabellone = datiTabellone;
    }

    public void setGiocatori(List<Giocatore> giocatori, Giocatore giocatoreAttivo) {
        this.giocatori = giocatori;
        this.giocatoreAttivo = giocatoreAttivo;
        repaint();
    }

    public void setGiocatoreAttivo(Giocatore giocatoreAttivo) {
        this.giocatoreAttivo = giocatoreAttivo;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int larghezzaPannello = getWidth();
        int altezzaPannello = getHeight();

        g2.setColor(new Color(45, 55, 48));
        g2.fillRect(0, 0, larghezzaPannello, altezzaPannello);

        int margine = 2;
        int dimTabellone = Math.min(larghezzaPannello, altezzaPannello) - margine * 2;
        if (dimTabellone < 320) dimTabellone = 320;

        double unita = dimTabellone / 11.7;
        int wNormale = (int) Math.round(unita);
        int wAngolo = (dimTabellone - wNormale * 9) / 2;
        dimTabellone = wAngolo * 2 + wNormale * 9;

        int startX = (larghezzaPannello - dimTabellone) / 2;
        int startY = (altezzaPannello - dimTabellone) / 2;

        Color verdeTabellone = new Color(214, 236, 217);
        g2.setColor(verdeTabellone);
        g2.fillRect(startX, startY, dimTabellone, dimTabellone);

        // Calcola e assegna le aree grafiche alle 40 caselle
        aggiornaGeometriaCaselle(startX, startY, dimTabellone, wAngolo, wNormale);

        // Disegna centro originale
        disegnaCentroTabellone(g2, startX + wAngolo, startY + wAngolo, dimTabellone - wAngolo * 2);

        // Disegna le 40 caselle
        g2.setStroke(new BasicStroke(1.5f));
        for (Casella casella : datiTabellone.getTutteLeCaselle()) {
            disegnaSingolaCasella(g2, casella, verdeTabellone);
        }

        // Bordi principali
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3f));
        g2.drawRect(startX, startY, dimTabellone, dimTabellone);
        g2.drawRect(startX + wAngolo, startY + wAngolo, dimTabellone - wAngolo * 2, dimTabellone - wAngolo * 2);

        // Disegna le pedine dei giocatori
        disegnaPedine(g2, wNormale);
    }

    private void aggiornaGeometriaCaselle(int startX, int startY, int dimTabellone, int wAngolo, int wNormale) {
        datiTabellone.getCasella(0).setAreaGrafica(new Rectangle(startX + dimTabellone - wAngolo, startY + dimTabellone - wAngolo, wAngolo, wAngolo));
        for (int i = 0; i < 9; i++) {
            int x = startX + dimTabellone - wAngolo - (i + 1) * wNormale;
            datiTabellone.getCasella(1 + i).setAreaGrafica(new Rectangle(x, startY + dimTabellone - wAngolo, wNormale, wAngolo));
        }
        datiTabellone.getCasella(10).setAreaGrafica(new Rectangle(startX, startY + dimTabellone - wAngolo, wAngolo, wAngolo));
        for (int i = 0; i < 9; i++) {
            int y = startY + dimTabellone - wAngolo - (i + 1) * wNormale;
            datiTabellone.getCasella(11 + i).setAreaGrafica(new Rectangle(startX, y, wAngolo, wNormale));
        }
        datiTabellone.getCasella(20).setAreaGrafica(new Rectangle(startX, startY, wAngolo, wAngolo));
        for (int i = 0; i < 9; i++) {
            int x = startX + wAngolo + i * wNormale;
            datiTabellone.getCasella(21 + i).setAreaGrafica(new Rectangle(x, startY, wNormale, wAngolo));
        }
        datiTabellone.getCasella(30).setAreaGrafica(new Rectangle(startX + dimTabellone - wAngolo, startY, wAngolo, wAngolo));
        for (int i = 0; i < 9; i++) {
            int y = startY + wAngolo + i * wNormale;
            datiTabellone.getCasella(31 + i).setAreaGrafica(new Rectangle(startX + dimTabellone - wAngolo, y, wAngolo, wNormale));
        }
    }

    private void disegnaPedine(Graphics2D g2, int wNormale) {
        if (giocatori == null || giocatori.isEmpty()) return;

        int diametroPedina = Math.max(15, (int) (wNormale * 0.38));
        int[][] offsets = {
            {-1, -1}, {1, -1},
            {-1,  1}, {1,  1},
            { 0, -1}, {0,  1}
        };

        for (int i = 0; i < giocatori.size(); i++) {
            Giocatore g = giocatori.get(i);
            Rectangle casellaAttuale = datiTabellone.getCasella(g.getPosizione()).getAreaGrafica();
            if (casellaAttuale == null) continue;

            int indiceSuCasella = 0;
            int totaleSuCasella = 0;
            for (int j = 0; j < giocatori.size(); j++) {
                if (giocatori.get(j).getPosizione() == g.getPosizione()) {
                    if (j < i) indiceSuCasella++;
                    totaleSuCasella++;
                }
            }

            int pedinaX = casellaAttuale.x + (casellaAttuale.width - diametroPedina) / 2;
            int pedinaY = casellaAttuale.y + (casellaAttuale.height - diametroPedina) / 2;

            if (totaleSuCasella > 1) {
                int spostamento = Math.max(5, diametroPedina / 2);
                pedinaX += offsets[indiceSuCasella % offsets.length][0] * spostamento;
                pedinaY += offsets[indiceSuCasella % offsets.length][1] * spostamento;
            }

            if (g == giocatoreAttivo) {
                g2.setColor(new Color(255, 255, 255, 210));
                g2.fillOval(pedinaX - 3, pedinaY - 3, diametroPedina + 6, diametroPedina + 6);
            }

            g2.setColor(new Color(0, 0, 0, 90));
            g2.fillOval(pedinaX + 2, pedinaY + 3, diametroPedina, diametroPedina);

            g2.setColor(g.getColorePedina());
            g2.fillOval(pedinaX, pedinaY, diametroPedina, diametroPedina);

            g2.setColor(new Color(255, 255, 255, 130));
            g2.fillOval(pedinaX + diametroPedina / 4, pedinaY + diametroPedina / 5, diametroPedina / 3, diametroPedina / 3);

            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(pedinaX, pedinaY, diametroPedina, diametroPedina);
        }
    }

    private void disegnaCentroTabellone(Graphics2D g2, int cx, int cy, int size) {
        int midX = cx + size / 2;
        int midY = cy + size / 2;

        AffineTransform originale = g2.getTransform();
        g2.rotate(Math.toRadians(-45), midX, midY);

        int bannerW = (int) (size * 0.72);
        int bannerH = (int) (size * 0.17);
        int bx = midX - bannerW / 2;
        int by = midY - bannerH / 2;

        g2.setColor(new Color(220, 25, 30));
        g2.fillRect(bx, by, bannerW, bannerH);
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3f));
        g2.drawRect(bx + 3, by + 3, bannerW - 6, bannerH - 6);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRect(bx, by, bannerW, bannerH);

        int fontSize = Math.max(14, (int) (bannerH * 0.62));
        g2.setFont(new Font("Arial", Font.BOLD, fontSize));
        FontMetrics fm = g2.getFontMetrics();
        String titolo = "MEUCCIOPOLY";
        while (fm.stringWidth(titolo) > bannerW - 20 && fontSize > 10) {
            fontSize--;
            g2.setFont(new Font("Arial", Font.BOLD, fontSize));
            fm = g2.getFontMetrics();
        }
        g2.setColor(Color.WHITE);
        g2.drawString(titolo, midX - fm.stringWidth(titolo) / 2, midY + fm.getAscent() / 2 - 2);

        int cardW = (int) (size * 0.25);
        int cardH = (int) (size * 0.16);
        int offsetCard = (int) (size * 0.30);

        disegnaSpazioMazzo(g2, midX - cardW / 2, midY - offsetCard - cardH / 2, cardW, cardH, "PROBABILITÀ", new Color(0, 114, 188));
        disegnaSpazioMazzo(g2, midX - cardW / 2, midY + offsetCard - cardH / 2, cardW, cardH, "IMPREVISTI", new Color(230, 80, 20));

        g2.setTransform(originale);
    }

    private void disegnaSpazioMazzo(Graphics2D g2, int x, int y, int w, int h, String testo, Color coloreBordo) {
        g2.setColor(coloreBordo);
        g2.setStroke(new BasicStroke(2.2f));
        g2.drawRect(x, y, w, h);

        int fSize = Math.max(9, h / 5);
        g2.setFont(new Font("Arial", Font.BOLD, fSize));
        FontMetrics fm = g2.getFontMetrics();
        while (fm.stringWidth(testo) > w - 8 && fSize > 7) {
            fSize--;
            g2.setFont(new Font("Arial", Font.BOLD, fSize));
            fm = g2.getFontMetrics();
        }
        g2.drawString(testo, x + (w - fm.stringWidth(testo)) / 2, y + h / 2 + fm.getAscent() / 3);
    }

    private void disegnaSingolaCasella(Graphics2D g2, Casella casella, Color bg) {
        Rectangle r = casella.getAreaGrafica();
        int indice = casella.getIndice();

        g2.setColor(bg);
        g2.fillRect(r.x, r.y, r.width, r.height);

        if (casella.isAngolo()) {
            disegnaAngolo(g2, indice, r);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRect(r.x, r.y, r.width, r.height);
            return;
        }

        int lato = indice / 10;
        Color fasciaColore = casella.getColore();
        AffineTransform old = g2.getTransform();

        int w, h;
        if (lato == 0) {
            w = r.width;
            h = r.height;
            g2.translate(r.x, r.y);
        } else if (lato == 1) {
            w = r.height;
            h = r.width;
            g2.translate(r.x + r.width, r.y);
            g2.rotate(Math.toRadians(90));
        } else if (lato == 2) {
            w = r.width;
            h = r.height;
            g2.translate(r.x + r.width, r.y + r.height);
            g2.rotate(Math.toRadians(180));
        } else {
            w = r.height;
            h = r.width;
            g2.translate(r.x, r.y + r.height);
            g2.rotate(Math.toRadians(-90));
        }

        int altezzaFascia = (int) (h * 0.21);
        int topTesto = 7;

        if (fasciaColore != null) {
            g2.setColor(fasciaColore);
            g2.fillRect(0, 0, w, altezzaFascia);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawLine(0, altezzaFascia, w, altezzaFascia);
            topTesto = altezzaFascia + 6;

            // Disegna eventuali case (1..4) o albergo (5) nella fascia
            int nCase = casella.getNumeroCase();
            if (nCase == 5) {
                int albW = (int) (w * 0.42);
                int albH = Math.max(6, altezzaFascia - 6);
                g2.setColor(new Color(220, 20, 20));
                g2.fillRect((w - albW) / 2, (altezzaFascia - albH) / 2, albW, albH);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRect((w - albW) / 2, (altezzaFascia - albH) / 2, albW, albH);
            } else if (nCase > 0) {
                int casaSize = Math.max(5, Math.min((w - 10) / 4, altezzaFascia - 6));
                int spazioTot = nCase * casaSize + (nCase - 1) * 2;
                int startCasaX = (w - spazioTot) / 2;
                int casaY = (altezzaFascia - casaSize) / 2;
                for (int c = 0; c < nCase; c++) {
                    g2.setColor(new Color(0, 140, 45));
                    g2.fillRect(startCasaX + c * (casaSize + 2), casaY, casaSize, casaSize);
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(1f));
                    g2.drawRect(startCasaX + c * (casaSize + 2), casaY, casaSize, casaSize);
                }
            }
        }

        // Barra colorata in basso se la casella è stata acquistata
        if (casella.getProprietario() != null) {
            g2.setColor(casella.getProprietario().getColorePedina());
            g2.fillRect(2, h - 6, w - 4, 5);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(0.8f));
            g2.drawRect(2, h - 6, w - 4, 5);
        }

        String prezzo = casella.getPrezzoTesto();
        int fontSizeIniziale = Math.max(10, (int) (w / 5.2));
        int spazioDisponibileH = h - topTesto - (prezzo.isEmpty() ? 6 : 20);
        g2.setColor(Color.BLACK);
        disegnaTestoCentratoAdattivo(g2, casella.getNome().toUpperCase(), w, topTesto, spazioDisponibileH, fontSizeIniziale);

        if (!prezzo.isEmpty()) {
            int pSize = Math.max(9, (int) (w / 6.0));
            g2.setFont(new Font("Arial", Font.BOLD, pSize));
            FontMetrics fm = g2.getFontMetrics();
            while (fm.stringWidth(prezzo) > w - 6 && pSize > 6) {
                pSize--;
                g2.setFont(new Font("Arial", Font.BOLD, pSize));
                fm = g2.getFontMetrics();
            }
            g2.setColor(new Color(25, 25, 25));
            g2.drawString(prezzo, (w - fm.stringWidth(prezzo)) / 2, h - 7);
        }

        g2.setTransform(old);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRect(r.x, r.y, r.width, r.height);
    }

    private void disegnaAngolo(Graphics2D g2, int indice, Rectangle r) {
        AffineTransform old = g2.getTransform();
        int fSize = Math.max(10, (int) (r.width / 6.0));

        if (indice == 0) {
            g2.translate(r.x + r.width / 2, r.y + r.height / 2);
            g2.rotate(Math.toRadians(-45));
            g2.setColor(new Color(220, 25, 30));
            g2.setFont(new Font("Arial", Font.BOLD, (int) (fSize * 1.45)));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString("VIA!", -fm.stringWidth("VIA!") / 2, 0);

            int arrowW = (int) (r.width * 0.55);
            g2.fillRect(-arrowW / 2 + 6, 8, arrowW - 6, 5);
            int[] px = {-arrowW / 2, -arrowW / 2 + 10, -arrowW / 2 + 10};
            int[] py = {10, 4, 17};
            g2.fillPolygon(px, py, 3);

        } else if (indice == 10) {
            int boxSize = (int) (r.width * 0.66);
            int bx = r.x + r.width - boxSize;
            int by = r.y;

            g2.setColor(new Color(245, 130, 32));
            g2.fillRect(bx, by, boxSize, boxSize);
            g2.setColor(Color.BLACK);
            g2.drawRect(bx, by, boxSize, boxSize);

            int cellSize = (int) (boxSize * 0.65);
            int cx = bx + (boxSize - cellSize) / 2;
            int cy = by + (boxSize - cellSize) / 2;
            g2.setColor(Color.WHITE);
            g2.fillRect(cx, cy, cellSize, cellSize);
            g2.setColor(Color.BLACK);
            g2.drawRect(cx, cy, cellSize, cellSize);
            for (int i = 1; i <= 3; i++) {
                int sx = cx + (cellSize * i) / 4;
                g2.drawLine(sx, cy, sx, cy + cellSize);
            }

            int pFont = Math.max(8, fSize - 2);
            g2.setFont(new Font("Arial", Font.BOLD, pFont));
            FontMetrics fm = g2.getFontMetrics();
            while (fm.stringWidth("PRIGIONE") > r.width - 8 && pFont > 6) {
                pFont--;
                g2.setFont(new Font("Arial", Font.BOLD, pFont));
                fm = g2.getFontMetrics();
            }
            g2.drawString("PRIGIONE", r.x + 4, r.y + r.height - 5);

        } else if (indice == 20) {
            g2.translate(r.x + r.width / 2, r.y + r.height / 2);
            g2.rotate(Math.toRadians(135));
            int pFont = Math.max(8, fSize - 1);
            g2.setFont(new Font("Arial", Font.BOLD, pFont));
            FontMetrics fm = g2.getFontMetrics();
            while (fm.stringWidth("PARCHEGGIO") > r.width - 6 && pFont > 6) {
                pFont--;
                g2.setFont(new Font("Arial", Font.BOLD, pFont));
                fm = g2.getFontMetrics();
            }
            g2.setColor(new Color(220, 25, 30));
            g2.drawString("PARCHEGGIO", -fm.stringWidth("PARCHEGGIO") / 2, -3);
            g2.setColor(Color.BLACK);
            g2.drawString("GRATUITO", -fm.stringWidth("GRATUITO") / 2, pFont + 2);

        } else if (indice == 30) {
            g2.translate(r.x + r.width / 2, r.y + r.height / 2);
            g2.rotate(Math.toRadians(-135));
            int pFont = Math.max(8, fSize - 1);
            g2.setFont(new Font("Arial", Font.BOLD, pFont));
            FontMetrics fm = g2.getFontMetrics();
            while (fm.stringWidth("IN PRIGIONE!") > r.width - 6 && pFont > 6) {
                pFont--;
                g2.setFont(new Font("Arial", Font.BOLD, pFont));
                fm = g2.getFontMetrics();
            }
            g2.setColor(new Color(0, 114, 188));
            g2.drawString("IN PRIGIONE!", -fm.stringWidth("IN PRIGIONE!") / 2, 4);
        }

        g2.setTransform(old);
    }

    private void disegnaTestoCentratoAdattivo(Graphics2D g2, String testo, int larghezzaCasella, int startY, int maxAltezza, int fontSizeIniziale) {
        int maxLarghezza = larghezzaCasella - 8;
        String[] parole = testo.split(" ");
        int fontSize = fontSizeIniziale;
        List<String> righe = new ArrayList<>();
        FontMetrics fm;

        while (true) {
            g2.setFont(new Font("Arial", Font.BOLD, fontSize));
            fm = g2.getFontMetrics();
            righe.clear();

            boolean parolaTroppoLunga = false;
            String rigaCorrente = "";

            for (String parola : parole) {
                if (fm.stringWidth(parola) > maxLarghezza) {
                    parolaTroppoLunga = true;
                    break;
                }
                String provaRiga = rigaCorrente.isEmpty() ? parola : rigaCorrente + " " + parola;
                if (fm.stringWidth(provaRiga) <= maxLarghezza) {
                    rigaCorrente = provaRiga;
                } else {
                    righe.add(rigaCorrente);
                    rigaCorrente = parola;
                }
            }
            if (!rigaCorrente.isEmpty()) {
                righe.add(rigaCorrente);
            }

            int altezzaTotale = righe.size() * (fm.getHeight() - 1);
            if ((!parolaTroppoLunga && altezzaTotale <= maxAltezza) || fontSize <= 6) {
                break;
            }
            fontSize--;
        }

        int rigaY = startY + fm.getAscent();
        for (String riga : righe) {
            g2.drawString(riga, (larghezzaCasella - fm.stringWidth(riga)) / 2, rigaY);
            rigaY += fm.getHeight() - 1;
        }
    }
}