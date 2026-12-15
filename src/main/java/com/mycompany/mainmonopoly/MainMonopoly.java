package com.mycompany.mainmonopoly;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;

public class MainMonopoly {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Meucciopoly - Tabellone Ufficiale");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(950, 800);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setLayout(new BorderLayout());

            // 1. Scelta giocatori e pedine (integrata in GestoreTurni)
            List<Giocatore> giocatori = GestoreTurni.scegliGiocatori(frame);
            if (giocatori == null) System.exit(0);

            // 2. Setup componenti principali
            Random random = new Random();
            GraficaDadi graficaDadi = new GraficaDadi();
            TabelloneDati datiTabellone = new TabelloneDati();
            GestoreTurni gestoreTurni = new GestoreTurni(giocatori, datiTabellone.getNumeroCaselle());
            MazzoCarteSpeciali mazziSpeciali = new MazzoCarteSpeciali();
            List<CartaProprieta> tutteLeCarte = CartaProprieta.creaTutteLeCarte();

            PannelloTabellone pannelloTabellone = new PannelloTabellone(datiTabellone);
            pannelloTabellone.setGiocatori(giocatori, gestoreTurni.getGiocatoreCorrente());

            frame.add(pannelloTabellone, BorderLayout.CENTER);

            // 3. Barra inferiore
            JPanel pannelloInferiore = new JPanel(new BorderLayout());
            pannelloInferiore.setBackground(new Color(35, 45, 38));

            // Sinistra: Menu carte + Info turno attuale
            JPanel pannelloSinistra = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6));
            pannelloSinistra.setOpaque(false);

            JButton bottoneMostraCarte = new JButton("Mostra carte");
            bottoneMostraCarte.setFont(new Font("Trebuchet MS", Font.BOLD, 13));
            pannelloSinistra.add(bottoneMostraCarte);

            JLabel labelTurno = new JLabel();
            labelTurno.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
            labelTurno.setForeground(Color.WHITE);
            pannelloSinistra.add(labelTurno);

            // Centro: Stato dadi e casella corrente
            JPanel pannelloCentro = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
            pannelloCentro.setOpaque(false);

            JLabel labelTotale = new JLabel("Partenza: VIA!");
            labelTotale.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
            labelTotale.setForeground(Color.WHITE);
            pannelloCentro.add(labelTotale);

            // Destra: Pulsanti azione e dadi
            JPanel pannelloDestra = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 3));
            pannelloDestra.setOpaque(false);

            JButton bottoneLancia = new JButton("Lancia i dadi");
            bottoneLancia.setFont(new Font("Trebuchet MS", Font.BOLD, 13));

            JButton bottoneFineTurno = new JButton("Fine turno");
            bottoneFineTurno.setFont(new Font("Trebuchet MS", Font.BOLD, 13));
            bottoneFineTurno.setEnabled(false);

            JLabel labelDado1 = new JLabel(graficaDadi.getFaccia(1));
            JLabel labelDado2 = new JLabel(graficaDadi.getFaccia(1));

            pannelloDestra.add(bottoneLancia);
            pannelloDestra.add(bottoneFineTurno);
            pannelloDestra.add(labelDado1);
            pannelloDestra.add(labelDado2);

            // Aggiorna etichetta turno e pedina attiva
            Runnable aggiornaBarraTurno = () -> {
                Giocatore attuale = gestoreTurni.getGiocatoreCorrente();
                labelTurno.setText("Turno: " + attuale.getNome() + " (€ " + attuale.getSoldi() + ")");
                pannelloTabellone.setGiocatoreAttivo(attuale);
            };
            aggiornaBarraTurno.run();

            // Menu a tendina per "Mostra carte"
            JPopupMenu menuCarte = new JPopupMenu();
            JMenuItem itemTutteLeCarte = new JMenuItem("Mostra tutte le carte");
            JMenuItem itemCartePossedute = new JMenuItem("Le mie carte / Compra proprietà");

            itemTutteLeCarte.addActionListener(e -> {
                FinestraCarte finestra = new FinestraCarte(
                    frame,
                    "Meucciopoly - Tutti i Contratti",
                    tutteLeCarte
                );
                finestra.setVisible(true);
            });

            itemCartePossedute.addActionListener(e -> {
                Giocatore attuale = gestoreTurni.getGiocatoreCorrente();
                Casella casellaAttuale = datiTabellone.getCasella(attuale.getPosizione());
                CartaProprieta cartaSuCasella = trovaCarta(tutteLeCarte, casellaAttuale.getNome());

                FinestraCarte finestra = new FinestraCarte(
                    frame,
                    "Contratti di " + attuale.getNome(),
                    attuale.getCartePossedute(),
                    attuale,
                    casellaAttuale,
                    cartaSuCasella
                );
                finestra.setVisible(true);

                aggiornaBarraTurno.run();
                pannelloTabellone.repaint();
            });

            menuCarte.add(itemTutteLeCarte);
            menuCarte.add(itemCartePossedute);

            bottoneMostraCarte.addActionListener(e -> {
                menuCarte.show(bottoneMostraCarte, 0, bottoneMostraCarte.getHeight());
            });

            // 4. Azione lancio dadi
            bottoneLancia.addActionListener(e -> {
                int dado1 = random.nextInt(6) + 1;
                int dado2 = random.nextInt(6) + 1;
                int somma = dado1 + dado2;

                Giocatore attuale = gestoreTurni.getGiocatoreCorrente();
                int posizionePrecedente = attuale.getPosizione();

                gestoreTurni.muoviGiocatoreCorrente(somma);
                Casella casellaCorrente = datiTabellone.getCasella(attuale.getPosizione());

                labelDado1.setIcon(graficaDadi.getFaccia(dado1));
                labelDado2.setIcon(graficaDadi.getFaccia(dado2));
                labelTotale.setText("Totale: " + somma + "  |  Casella: " + casellaCorrente.getNome());
                pannelloTabellone.repaint();

                // Passaggio dal VIA! (+ € 200)
                if (attuale.getPosizione() < posizionePrecedente && attuale.getPosizione() != 10) {
                    attuale.setSoldi(attuale.getSoldi() + 200);
                    JOptionPane.showMessageDialog(
                        frame,
                        attuale.getNome() + " è passato dal VIA! Ritira € 200.",
                        "Passaggio dal VIA!",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }

                // Controllo caselle Probabilità o Imprevisti
                if (casellaCorrente.getNome().equalsIgnoreCase("Probabilità")
                        || casellaCorrente.getNome().equalsIgnoreCase("Imprevisti")) {

                    CartaSpeciale pescata = casellaCorrente.getNome().equalsIgnoreCase("Probabilità")
                            ? mazziSpeciali.pescaProbabilita()
                            : mazziSpeciali.pescaImprevisti();

                    String titoloPopUp = (pescata.getMazzo() == CartaSpeciale.TipoMazzo.PROBABILITA)
                            ? "PROBABILITÀ - " + attuale.getNome()
                            : "IMPREVISTI - " + attuale.getNome();

                    JOptionPane.showMessageDialog(
                        frame,
                        pescata.getTesto(),
                        titoloPopUp,
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    mazziSpeciali.applicaEffetto(pescata, attuale);
                    casellaCorrente = datiTabellone.getCasella(attuale.getPosizione());
                    labelTotale.setText("Totale: " + somma + "  |  Casella: " + casellaCorrente.getNome());
                    pannelloTabellone.repaint();
                }

                // Controllo caselle speciali fisse (Vai in Prigione e Tasse)
                if (casellaCorrente.getIndice() == 30) {
                    attuale.setPosizione(10);
                    JOptionPane.showMessageDialog(
                        frame,
                        "Sei finito su IN PRIGIONE! Vai direttamente in cella.",
                        "In Prigione!",
                        JOptionPane.WARNING_MESSAGE
                    );
                    labelTotale.setText(attuale.getNome() + " va in Prigione!");
                } else if (casellaCorrente.getIndice() == 4) {
                    attuale.setSoldi(attuale.getSoldi() - 200);
                    JOptionPane.showMessageDialog(frame, "Tassa Patrimoniale: paghi € 200.", "Tassa", JOptionPane.WARNING_MESSAGE);
                } else if (casellaCorrente.getIndice() == 38) {
                    attuale.setSoldi(attuale.getSoldi() - 100);
                    JOptionPane.showMessageDialog(frame, "Tassa di Lusso: paghi € 100.", "Tassa", JOptionPane.WARNING_MESSAGE);
                }

                // Acquisto proprietà libera OPPURE pagamento affitto al proprietario
                CartaProprieta cartaTrovata = trovaCarta(tutteLeCarte, casellaCorrente.getNome());
                if (cartaTrovata != null) {
                    if (casellaCorrente.getProprietario() == null) {
                        if (attuale.getSoldi() >= cartaTrovata.getPrezzo()) {
                            int scelta = JOptionPane.showConfirmDialog(
                                frame,
                                "Vuoi acquistare " + cartaTrovata.getNome() + " per € " + cartaTrovata.getPrezzo() + "?\n(Tuo saldo attuale: € " + attuale.getSoldi() + ")",
                                "Acquista Proprietà",
                                JOptionPane.YES_NO_OPTION,
                                JOptionPane.QUESTION_MESSAGE
                            );

                            if (scelta == JOptionPane.YES_OPTION) {
                                attuale.setSoldi(attuale.getSoldi() - cartaTrovata.getPrezzo());
                                casellaCorrente.setProprietario(attuale);
                                attuale.aggiungiCarta(cartaTrovata);
                                labelTotale.setText(attuale.getNome() + " ha acquistato " + cartaTrovata.getNome() + "!");
                            }
                        } else {
                            JOptionPane.showMessageDialog(
                                frame,
                                "Sei su " + cartaTrovata.getNome() + " (€ " + cartaTrovata.getPrezzo() + "), ma non hai abbastanza soldi!",
                                "Saldo insufficiente",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }
                    } else if (casellaCorrente.getProprietario() != attuale) {
                        Giocatore proprietario = casellaCorrente.getProprietario();
                        int affitto = calcolaAffitto(cartaTrovata, casellaCorrente, proprietario, somma);

                        attuale.setSoldi(attuale.getSoldi() - affitto);
                        proprietario.setSoldi(proprietario.getSoldi() + affitto);

                        JOptionPane.showMessageDialog(
                            frame,
                            casellaCorrente.getNome() + " appartiene a " + proprietario.getNome() + "!\n" +
                            attuale.getNome() + " paga € " + affitto + " di affitto a " + proprietario.getNome() + ".",
                            "Pagamento Affitto",
                            JOptionPane.WARNING_MESSAGE
                        );

                        labelTotale.setText(attuale.getNome() + " paga € " + affitto + " a " + proprietario.getNome());
                    }
                }

                // ==========================================================
                // TODO: AGGIUNGI QUI ALTRE TUE REGOLE (es. costruzione case)
                // ==========================================================

                aggiornaBarraTurno.run();
                pannelloTabellone.repaint();
                bottoneLancia.setEnabled(false);
                bottoneFineTurno.setEnabled(true);
            });

            // 5. Azione fine turno
            bottoneFineTurno.addActionListener(e -> {
                gestoreTurni.prossimoTurno();
                Giocatore prossimo = gestoreTurni.getGiocatoreCorrente();
                Casella casellaProssimo = datiTabellone.getCasella(prossimo.getPosizione());

                labelTotale.setText("Tocca a " + prossimo.getNome() + "  |  Casella: " + casellaProssimo.getNome());
                aggiornaBarraTurno.run();
                pannelloTabellone.repaint();

                bottoneLancia.setEnabled(true);
                bottoneFineTurno.setEnabled(false);
            });

            pannelloInferiore.add(pannelloSinistra, BorderLayout.WEST);
            pannelloInferiore.add(pannelloCentro, BorderLayout.CENTER);
            pannelloInferiore.add(pannelloDestra, BorderLayout.EAST);

            frame.add(pannelloInferiore, BorderLayout.SOUTH);
            frame.setVisible(true);
        });
    }

    private static CartaProprieta trovaCarta(List<CartaProprieta> carte, String nomeCasella) {
        for (CartaProprieta c : carte) {
            if (c.getNome().equalsIgnoreCase(nomeCasella)) {
                return c;
            }
        }
        return null;
    }

    private static int calcolaAffitto(CartaProprieta carta, Casella casella, Giocatore proprietario, int sommaDadi) {
        int[] rendite = carta.getRendite();

        if (carta.getTipo() == CartaProprieta.TipoCarta.TERRENO) {
            return rendite[casella.getNumeroCase()];
        } else if (carta.getTipo() == CartaProprieta.TipoCarta.STAZIONE) {
            int stazioni = 0;
            for (CartaProprieta c : proprietario.getCartePossedute()) {
                if (c.getTipo() == CartaProprieta.TipoCarta.STAZIONE) {
                    stazioni++;
                }
            }
            return rendite[Math.min(stazioni - 1, 3)];
        } else {
            int societa = 0;
            for (CartaProprieta c : proprietario.getCartePossedute()) {
                if (c.getTipo() == CartaProprieta.TipoCarta.SOCIETA) {
                    societa++;
                }
            }
            int moltiplicatore = (societa >= 2) ? rendite[1] : rendite[0];
            return sommaDadi * moltiplicatore;
        }
    }
}