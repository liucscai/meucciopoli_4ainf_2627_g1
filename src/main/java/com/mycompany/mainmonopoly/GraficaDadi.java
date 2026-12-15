package com.mycompany.mainmonopoly;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;

public class GraficaDadi {
    private static final int DIMENSIONE_DADO = 34;
    private final List<ImageIcon> facce = new ArrayList<>();

    public GraficaDadi() {
        for (int i = 1; i <= 6; i++) {
            facce.add(disegnaFacciaDado(i));
        }
    }

    public ImageIcon getFaccia(int valore) {
        if (valore < 1 || valore > 6) return facce.get(0);
        return facce.get(valore - 1);
    }

    private ImageIcon disegnaFacciaDado(int valore) {
        int size = DIMENSIONE_DADO;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int margine = size / 24;
        int curvatura = size / 5;

        g.setColor(Color.WHITE);
        g.fillRoundRect(margine, margine, size - margine * 2, size - margine * 2, curvatura, curvatura);
        g.setColor(Color.BLACK);
        g.drawRoundRect(margine, margine, size - margine * 2, size - margine * 2, curvatura, curvatura);

        int r = (int) (size * 0.14);
        int sx = (int) (size * 0.23);
        int cx = (size - r) / 2;
        int dx = size - sx - r;

        if (valore % 2 == 1) g.fillOval(cx, cx, r, r);
        if (valore >= 2) { g.fillOval(sx, sx, r, r); g.fillOval(dx, dx, r, r); }
        if (valore >= 4) { g.fillOval(dx, sx, r, r); g.fillOval(sx, dx, r, r); }
        if (valore == 6) { g.fillOval(sx, cx, r, r); g.fillOval(dx, cx, r, r); }

        g.dispose();
        return new ImageIcon(img);
    }
}