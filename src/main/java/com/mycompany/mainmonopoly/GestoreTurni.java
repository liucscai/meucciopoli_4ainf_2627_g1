package com.mycompany.mainmonopoly;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class GestoreTurni {
    private static final String[] NOMI_COLORI = {"Rosso", "Blu", "Verde", "Giallo", "Viola", "Arancione"};
    private static final Color[] COLORI = {
        new Color(225, 30, 30), new Color(0, 114, 188), new Color(0, 166, 81),
        new Color(245, 200, 0), new Color(150, 50, 200), new Color(245, 130, 32)
    };

    private final List<Giocatore> giocatori;
    private final int totaleCaselle;
    private int indiceTurno = 0;

    public GestoreTurni(List<Giocatore> giocatori, int totaleCaselle) {
        this.giocatori = giocatori;
        this.totaleCaselle = totaleCaselle;
    }

    public Giocatore getGiocatoreCorrente() {
        return giocatori.get(indiceTurno);
    }

    public void muoviGiocatoreCorrente(int passi) {
        getGiocatoreCorrente().sposta(passi, totaleCaselle);
    }

    public void prossimoTurno() {
        indiceTurno = (indiceTurno + 1) % giocatori.size();
    }

    // Finestra integrata per scegliere numero, nomi e colori dei giocatori
    public static List<Giocatore> scegliGiocatori(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Nuova Partita", true);
        dialog.setSize(400, 340);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout(8, 8));

        JComboBox<Integer> comboNum = new JComboBox<>(new Integer[]{2, 3, 4, 5, 6});
        JPanel top = new JPanel();
        top.add(new JLabel("Giocatori:"));
        top.add(comboNum);
        dialog.add(top, BorderLayout.NORTH);

        JPanel pannelloRighe = new JPanel();
        pannelloRighe.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        dialog.add(pannelloRighe, BorderLayout.CENTER);

        List<JTextField> campiNomi = new ArrayList<>();
        List<JComboBox<String>> comboColori = new ArrayList<>();
        List<Giocatore> risultato = new ArrayList<>();
        boolean[] confermato = {false};

        Runnable aggiornaRighe = () -> {
            int n = (Integer) comboNum.getSelectedItem();
            pannelloRighe.removeAll();
            pannelloRighe.setLayout(new GridLayout(6, 1, 6, 6));
            campiNomi.clear();
            comboColori.clear();

            for (int i = 0; i < n; i++) {
                JPanel riga = new JPanel(new BorderLayout(8, 0));
                JTextField txt = new JTextField("Giocatore " + (i + 1));
                JComboBox<String> col = new JComboBox<>(NOMI_COLORI);
                col.setSelectedIndex(i);

                riga.add(txt, BorderLayout.CENTER);
                riga.add(col, BorderLayout.EAST);
                campiNomi.add(txt);
                comboColori.add(col);
                pannelloRighe.add(riga);
            }
            pannelloRighe.revalidate();
            pannelloRighe.repaint();
        };

        JButton btnStart = new JButton("Avvia");
        btnStart.addActionListener(e -> {
            risultato.clear();
            Set<Integer> usati = new HashSet<>();

            for (int i = 0; i < campiNomi.size(); i++) {
                int idxColore = comboColori.get(i).getSelectedIndex();
                if (!usati.add(idxColore)) {
                    JOptionPane.showMessageDialog(dialog, "Scegli colori diversi per ogni giocatore!");
                    return;
                }
                String nome = campiNomi.get(i).getText().trim();
                if (nome.isEmpty()) nome = "Giocatore " + (i + 1);
                risultato.add(new Giocatore(nome, COLORI[idxColore], 1500));
            }
            confermato[0] = true;
            dialog.dispose();
        });
        dialog.add(btnStart, BorderLayout.SOUTH);

        comboNum.addActionListener(e -> aggiornaRighe.run());
        aggiornaRighe.run();

        dialog.setVisible(true);
        return confermato[0] ? risultato : null;
    }
}