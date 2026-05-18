/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.logic.GestorPartida;
import xiangqi.logic.GestorJugadores;
import xiangqi.model.Jugador;
import xiangqi.model.pieces.Pieza;
import javax.swing.*;
import java.awt.*;

/**
 * Ventana del juego — contiene el tablero y los controles de partida.
 */
/**
 *
 * @author ljmc2
 */
public class GameFrame extends JFrame {

    private final GestorPartida   gameManager;
    private final GestorJugadores playerManager;
    private final MainMenuFrame mainMenu;

    private BoardPanel boardPanel;
    private JLabel     lblTurn;
    private JLabel     lblStatus;

    public GameFrame(IGestorDatos dataManager, GestorJugadores playerManager,
                     Jugador redPlayer, Jugador blackPlayer) {
        this.playerManager = playerManager;
        this.mainMenu      = null; // se setea luego si se necesita
        this.gameManager   = new GestorPartida(redPlayer, blackPlayer, dataManager);
        buildUI();
        setupListeners();
    }

    // Constructor con referencia al menú para poder volver
    public GameFrame(IGestorDatos dataManager, GestorJugadores playerManager,
                     Jugador redPlayer, Jugador blackPlayer, MainMenuFrame mainMenu) {
        this.playerManager = playerManager;
        this.mainMenu      = mainMenu;
        this.gameManager   = new GestorPartida(redPlayer, blackPlayer, dataManager);
        buildUI();
        setupListeners();
    }

    private void buildUI() {
        setTitle("Xiangqi — Partida");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) { doResign(); }
        });
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(8, 8));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        main.setBackground(new Color(60, 30, 10));

        // Panel superior — info de turno
        JPanel top = new JPanel(new GridLayout(1, 2));
        top.setBackground(new Color(60, 30, 10));

        lblTurn = new JLabel("", SwingConstants.CENTER);
        lblTurn.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTurn.setForeground(Color.WHITE);

        lblStatus = new JLabel(" ", SwingConstants.CENTER);
        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblStatus.setForeground(new Color(255, 220, 150));

        top.add(lblTurn);
        top.add(lblStatus);
        main.add(top, BorderLayout.NORTH);

        // Tablero
        boardPanel = new BoardPanel(gameManager);
        main.add(boardPanel, BorderLayout.CENTER);

        // Panel inferior — botones
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        bottom.setBackground(new Color(60, 30, 10));

        JButton btnResign = new JButton("🏳  Retirar");
        btnResign.setBackground(new Color(150, 20, 20));
        btnResign.setForeground(Color.WHITE);
        btnResign.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnResign.setFocusPainted(false);
        btnResign.addActionListener(e -> doResign());

        bottom.add(btnResign);
        main.add(bottom, BorderLayout.SOUTH);

        add(main);
        pack();
        setLocationRelativeTo(null);
        updateTurnLabel();
    }

    private void setupListeners() {
        gameManager.setAlCambiarTablero(() -> {
            boardPanel.repaint();
            updateTurnLabel();
        });
        gameManager.setAlTerminarJuego(() -> {
            boardPanel.repaint();
            showGameOver();
        });
    }

    // -------------------------------------------------------------------------
    // Acciones
    // -------------------------------------------------------------------------

    private void doResign() {
        try {
            String current = gameManager.getJugadorActual().getNombreUsuario();
            int confirm = JOptionPane.showConfirmDialog(this,
                    current + ", ¿seguro que deseas retirarte?",
                    "Retiro", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                gameManager.rendirse();
            }
        } catch (Exception e) { /* nunca tronar */ }
    }

    private void showGameOver() {
        try {
            String msg = gameManager.getMensajeDeVictoria();
            JOptionPane.showMessageDialog(this, msg, "Fin del Juego",
                    JOptionPane.INFORMATION_MESSAGE);
            returnToMenu();
        } catch (Exception e) {
            returnToMenu();
        }
    }

    private void returnToMenu() {
        try {
            this.dispose();
            if (mainMenu != null) {
                mainMenu.returnFromGame();
            }
        } catch (Exception e) { /* nunca tronar */ }
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private void updateTurnLabel() {
        try {
            if (gameManager.getEstadoJuego() == GestorPartida.EstadoJuego.TERMINADO) return;
            String name  = gameManager.getJugadorActual().getNombreUsuario();
            Pieza.Color colorActual = gameManager.getTurnoActual();
            String colorTexto = (colorActual == Pieza.Color.ROJO) ? "🔴 ROJO" : "⚫ NEGRO";
            lblTurn.setText("Turno: " + name + "  (" + colorTexto + ")");
            lblStatus.setText("Selecciona una pieza para mover");
        } catch (Exception e) { /* nunca tronar */ }
    }
}
