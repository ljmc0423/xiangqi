/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.logic.GestorPartida;
import xiangqi.model.Tablero;
import xiangqi.model.pieces.Pieza;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel visual del tablero de Xiangqi.
 * 
 * - Dibuja el tablero con el río y los palacios.
 * - Dibuja las piezas con sus símbolos chinos.
 * - Maneja clics para seleccionar y mover piezas.
 * - Resalta la pieza seleccionada y sus movimientos válidos.
 */
/**
 *
 * @author ljmc2
 */
public class BoardPanel extends JPanel {

    private static final int CELL     = 64;  // píxeles por celda
    private static final int MARGIN   = 40;  // margen exterior
    private static final int WIDTH    = CELL * (Tablero.COLUMNAS - 1) + MARGIN * 2;
    private static final int HEIGHT   = CELL * (Tablero.FILAS - 1) + MARGIN * 2;

    private final GestorPartida gameManager;

    // Selección actual
    private int selectedRow = -1;
    private int selectedCol = -1;

    // Colores del tablero
    private static final Color COLOR_TABLERO      = new Color(240, 200, 120);
    private static final Color COLOR_RIO      = new Color(180, 220, 255);
    private static final Color COLOR_PALACIO     = new Color(255, 240, 180);
    private static final Color COLOR_LINEA       = new Color(80, 50, 20);
    private static final Color COLOR_SELECCIONADA   = new Color(255, 255, 0, 180);
    private static final Color COLOR_MOVIMIENTO_VALIDO = new Color(0, 200, 0, 120);
    private static final Color COLOR_PIEZA_ROJA  = new Color(180, 20, 20);
    private static final Color COLOR_PIEZA_NEGRA= new Color(20, 20, 20);
    private static final Color COLOR_FONDO_PIEZA   = new Color(255, 235, 180);

    public BoardPanel(GestorPartida gameManager) {
        this.gameManager = gameManager;
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(COLOR_TABLERO);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });
    }

    // -------------------------------------------------------------------------
    // Pintar
    // -------------------------------------------------------------------------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        try {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            drawRiver(g2);
            drawPalaces(g2);
            drawGrid(g2);
            drawSelectionHighlight(g2);
            drawPieces(g2);
            drawCaptureIndicators(g2);
        } catch (Exception e) { /* nunca tronar */ }
    }

    private void drawRiver(Graphics2D g) {
        // El río está entre filas 4 y 5
        int y1 = rowToY(4);
        int y2 = rowToY(5);
        int x1 = MARGIN;
        int x2 = MARGIN + CELL * (Tablero.COLUMNAS - 1);
        g.setColor(COLOR_RIO);
        g.fillRect(x1, y1, x2 - x1, y2 - y1);

        // Texto del río
        g.setColor(COLOR_LINEA);
        g.setFont(new Font("Serif", Font.ITALIC, 13));
        g.drawString("楚河", x1 + 30, (y1 + y2) / 2 + 5);
        g.drawString("漢界", x2 - 70, (y1 + y2) / 2 + 5);
    }

    private void drawPalaces(Graphics2D g) {
        g.setColor(COLOR_PALACIO);
        // Palacio BLACK: filas 0-2, cols 3-5
        int bx = colToX(3), by = rowToY(0);
        g.fillRect(bx, by, CELL * 2, CELL * 2);
        // Palacio RED: filas 7-9, cols 3-5
        int rx = colToX(3), ry = rowToY(7);
        g.fillRect(rx, ry, CELL * 2, CELL * 2);

        // Diagonales del palacio
        g.setColor(COLOR_LINEA);
        g.setStroke(new BasicStroke(1));
        // BLACK palace diagonals
        g.drawLine(colToX(3), rowToY(0), colToX(5), rowToY(2));
        g.drawLine(colToX(5), rowToY(0), colToX(3), rowToY(2));
        // RED palace diagonals
        g.drawLine(colToX(3), rowToY(7), colToX(5), rowToY(9));
        g.drawLine(colToX(5), rowToY(7), colToX(3), rowToY(9));
    }

    private void drawGrid(Graphics2D g) {
        g.setColor(COLOR_LINEA);
        g.setStroke(new BasicStroke(1.5f));

        // Líneas horizontales
        for (int r = 0; r < Tablero.FILAS; r++) {
            g.drawLine(MARGIN, rowToY(r), MARGIN + CELL * (Tablero.COLUMNAS - 1), rowToY(r));
        }
        // Líneas verticales — con corte en el río
        for (int c = 0; c < Tablero.COLUMNAS; c++) {
            if (c == 0 || c == Tablero.COLUMNAS - 1) {
                // Columnas externas: línea completa
                g.drawLine(colToX(c), rowToY(0), colToX(c), rowToY(Tablero.FILAS - 1));
            } else {
                // Columnas internas: dos mitades separadas por el río
                g.drawLine(colToX(c), rowToY(0), colToX(c), rowToY(4));
                g.drawLine(colToX(c), rowToY(5), colToX(c), rowToY(Tablero.FILAS - 1));
            }
        }
    }

    /** Dibuja el resaltado de la pieza seleccionada y los puntos verdes de movimiento libre */
    private void drawSelectionHighlight(Graphics2D g) {
        if (selectedRow == -1) return;
        Tablero tablero = gameManager.getTablero();

        // Resaltar pieza seleccionada con amarillo
        g.setColor(COLOR_SELECCIONADA);
        g.fillOval(colToX(selectedCol) - CELL / 2 + 4,
                   rowToY(selectedRow) - CELL / 2 + 4,
                   CELL - 8, CELL - 8);

        // Puntos verdes solo en casillas VACÍAS válidas
        Pieza pieza = tablero.getPieza(selectedRow, selectedCol);
        if (pieza == null) return;

        g.setColor(COLOR_MOVIMIENTO_VALIDO);
        for (int r = 0; r < Tablero.FILAS; r++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (tablero.estaVacia(r, c) && pieza.esMovimientoValido(selectedRow, selectedCol, r, c, tablero)) {
                    g.fillOval(colToX(c) - 10, rowToY(r) - 10, 20, 20);
                }
            }
        }
    }

    /** Dibuja anillo rojo encima de piezas enemigas capturables — se llama DESPUÉS de drawPieces */
    private void drawCaptureIndicators(Graphics2D g) {
        if (selectedRow == -1) return;
        Tablero tablero = gameManager.getTablero();

        Pieza pieza = tablero.getPieza(selectedRow, selectedCol);
        if (pieza == null) return;

        int r2 = CELL / 2 - 4;
        g.setStroke(new BasicStroke(3f));
        for (int r = 0; r < Tablero.FILAS; r++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                Pieza piezaDestino = tablero.getPieza(r, c);
                // Solo casillas con pieza enemiga donde el movimiento es válido
                if (piezaDestino != null && piezaDestino.getColorPieza() != pieza.getColorPieza()
                        && pieza.esMovimientoValido(selectedRow, selectedCol, r, c, tablero)) {
                    // Anillo rojo translúcido encima de la pieza
                    g.setColor(new Color(220, 40, 40, 200));
                    g.drawOval(colToX(c) - r2, rowToY(r) - r2, r2 * 2, r2 * 2);
                    // Segundo anillo más pequeño para que destaque
                    g.setColor(new Color(255, 80, 80, 150));
                    g.drawOval(colToX(c) - r2 + 4, rowToY(r) - r2 + 4, r2 * 2 - 8, r2 * 2 - 8);
                }
            }
        }
        g.setStroke(new BasicStroke(1f));
    }

    private void drawPieces(Graphics2D g) {
        Tablero tablero = gameManager.getTablero();
        for (int r = 0; r < Tablero.FILAS; r++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                Pieza pieza = tablero.getPieza(r, c);
                if (pieza != null) dibujarPieza(g, pieza, r, c);
            }
        }
    }

    private void dibujarPieza(Graphics2D g, Pieza pieza, int fila, int columna) {
        int cx = colToX(columna);
        int cy = rowToY(fila);
        int r  = CELL / 2 - 4;

        boolean esPiezaRoja = pieza.getColorPieza() == Pieza.Color.ROJO;

        // Fondo circular
        g.setColor(COLOR_FONDO_PIEZA);
        g.fillOval(cx - r, cy - r, r * 2, r * 2);

        // Borde de la pieza
        g.setColor(esPiezaRoja ? COLOR_PIEZA_ROJA : COLOR_PIEZA_NEGRA);
        g.setStroke(new BasicStroke(2.5f));
        g.drawOval(cx - r, cy - r, r * 2, r * 2);
        g.setStroke(new BasicStroke(1f));
        g.drawOval(cx - r + 3, cy - r + 3, r * 2 - 6, r * 2 - 6);

        // Símbolo chino
        g.setFont(new Font("Serif", Font.BOLD, 18));
        FontMetrics fm = g.getFontMetrics();
        String sym = pieza.getSimbolo();
        int tx = cx - fm.stringWidth(sym) / 2;
        int ty = cy + fm.getAscent() / 2 - 2;
        g.drawString(sym, tx, ty);
    }

    // -------------------------------------------------------------------------
    // Interacción
    // -------------------------------------------------------------------------

    private void handleClick(int px, int py) {
        try {
            if (gameManager.getEstadoJuego() == GestorPartida.EstadoJuego.TERMINADO) return;

            int col = Math.round((float)(px - MARGIN) / CELL);
            int row = Math.round((float)(py - MARGIN) / CELL);

            if (!gameManager.getTablero().dentroDelTablero(row, col)) return;

            if (selectedRow == -1) {
                // Primera selección: elegir pieza propia
                Pieza pieza = gameManager.getTablero().getPieza(row, col);
                if (pieza != null && pieza.getColorPieza() == gameManager.getTurnoActual()) {
                    selectedRow = row;
                    selectedCol = col;
                }
            } else {
                // Segunda selección: intentar mover
                if (row == selectedRow && col == selectedCol) {
                    // Deseleccionar
                    selectedRow = -1;
                    selectedCol = -1;
                } else {
                    boolean moved = gameManager.intentarMover(selectedRow, selectedCol, row, col);
                    selectedRow = -1;
                    selectedCol = -1;
                    if (!moved) {
                        // Si hizo clic en otra pieza propia, seleccionarla
                        Pieza pieza = gameManager.getTablero().getPieza(row, col);
                        if (pieza != null && pieza.getColorPieza() == gameManager.getTurnoActual()) {
                            selectedRow = row;
                            selectedCol = col;
                        }
                    }
                }
            }
            repaint();
        } catch (Exception e) { /* nunca tronar */ }
    }

    // -------------------------------------------------------------------------
    // Coordenadas
    // -------------------------------------------------------------------------

    private int colToX(int col) { return MARGIN + col * CELL; }
    private int rowToY(int row) { return MARGIN + row * CELL; }
}
