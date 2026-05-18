/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.logic.GestorJugadores;
import xiangqi.model.Jugador;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Menú Principal — aparece después del iniciarSesion.
 */
/**
 *
 * @author ljmc2
 */
public class MainMenuFrame extends JFrame {

    private final IGestorDatos  dataManager;
    private final GestorJugadores playerManager;

    public MainMenuFrame(IGestorDatos dataManager, GestorJugadores playerManager) {
        this.dataManager   = dataManager;
        this.playerManager = playerManager;
        buildUI();
    }

    private void buildUI() {
        Jugador me = playerManager.getJugadorConSesion();
        setTitle("Xiangqi — Menú Principal  |  " + me.getNombreUsuario());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) {
                int confirm = javax.swing.JOptionPane.showConfirmDialog(
                    MainMenuFrame.this, "¿Seguro que deseas salir?", "Salir",
                    javax.swing.JOptionPane.YES_NO_OPTION);
                if (confirm == javax.swing.JOptionPane.YES_OPTION) System.exit(0);
            }
        });
        setSize(380, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        main.setBackground(new Color(245, 235, 210));

        // Bienvenida
        JLabel welcome = new JLabel("Bienvenido, " + me.getNombreUsuario(), SwingConstants.CENTER);
        welcome.setFont(new Font("Serif", Font.BOLD, 20));
        welcome.setForeground(new Color(150, 20, 20));
        main.add(welcome, BorderLayout.NORTH);

        // Botones del menú
        JPanel buttons = new JPanel(new GridLayout(5, 1, 0, 12));
        buttons.setOpaque(false);

        JButton btnPlay    = makeButton("♟  Jugar Xiangqi",        new Color(150, 20, 20));
        JButton btnAccount = makeButton("👤  Mi Cuenta",           new Color(60, 80, 140));
        JButton btnRanking = makeButton("🏆  Ranking de Jugadores", new Color(140, 100, 20));
        JButton btnLogs    = makeButton("📋  Mis Últimos Partidos", new Color(60, 120, 80));
        JButton btnLogout  = makeButton("🚪  Log Out",             new Color(80, 80, 80));

        btnPlay.addActionListener(e    -> doPlay());
        btnAccount.addActionListener(e -> doAccount());
        btnRanking.addActionListener(e -> doRanking());
        btnLogs.addActionListener(e    -> doLogs());
        btnLogout.addActionListener(e  -> doLogout());

        buttons.add(btnPlay);
        buttons.add(btnAccount);
        buttons.add(btnRanking);
        buttons.add(btnLogs);
        buttons.add(btnLogout);

        main.add(buttons, BorderLayout.CENTER);
        add(main);
    }

    // -------------------------------------------------------------------------
    // Acciones
    // -------------------------------------------------------------------------

    private void doPlay() {
        try {
            List<Jugador> opponents = playerManager.getOponentesDisponibles();
            if (opponents.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No hay otros jugadores registrados para jugar.\nCrea otro jugador primero.",
                        "Sin oponentes", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Seleccionar oponente
            String[] names = opponents.stream().map(Jugador::getNombreUsuario).toArray(String[]::new);
            String chosen = (String) JOptionPane.showInputDialog(
                    this,
                    "Selecciona tu oponente:",
                    "Nueva Partida",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    names,
                    names[0]);

            if (chosen == null) return; // canceló

            Jugador opponent = null;
            for (Jugador p : opponents) {
                if (p.getNombreUsuario().equals(chosen)) { opponent = p; break; }
            }
            if (opponent == null) return;

            GameFrame game = new GameFrame(
                    dataManager, playerManager,
                    playerManager.getJugadorConSesion(), opponent, this);
            game.setVisible(true);
            this.setVisible(false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al iniciar partida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doAccount() {
        try {
            AccountFrame account = new AccountFrame(dataManager, playerManager, this);
            account.setVisible(true);
        } catch (Exception e) { /* nunca tronar */ }
    }

    private void doRanking() {
        try {
            RankingFrame ranking = new RankingFrame(playerManager, this);
            ranking.setVisible(true);
        } catch (Exception e) { /* nunca tronar */ }
    }

    private void doLogs() {
        try {
            LogsFrame logs = new LogsFrame(dataManager, playerManager.getJugadorConSesion(), this);
            logs.setVisible(true);
        } catch (Exception e) { /* nunca tronar */ }
    }

    private void doLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas cerrar sesión?", "Log Out",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            playerManager.cerrarSesion();
            StartMenuFrame start = new StartMenuFrame(dataManager);
            start.setVisible(true);
            this.dispose();
        }
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private JButton makeButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return btn;
    }

    /** Llamado desde GameFrame cuando termina la partida */
    public void returnFromGame() {
        this.setVisible(true);
    }
}
