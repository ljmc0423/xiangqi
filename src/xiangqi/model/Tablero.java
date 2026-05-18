/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model;

import xiangqi.model.pieces.Pieza;

/**
 * Tablero de Xiangqi: 10 filas x 9 columnas.
 *
 * Coordenadas:
 *   fila 0  = lado NEGRO (parte superior)
 *   fila 9  = lado ROJO  (parte inferior)
 *
 * El río está entre filas 4 y 5.
 * Palacio ROJO:  filas 7-9, cols 3-5
 * Palacio NEGRO: filas 0-2, cols 3-5
 */
/**
 *
 * @author ljmc2
 */
public class Tablero {

    public static final int FILAS    = 10;
    public static final int COLUMNAS = 9;

    // Alias para compatibilidad con código existente
    public static final int ROWS = FILAS;
    public static final int COLS = COLUMNAS;

    private Pieza[][] cuadricula;

    public Tablero() {
        cuadricula = new Pieza[FILAS][COLUMNAS];
    }

    public Pieza getPieza(int fila, int columna) {
        if (!dentroDelTablero(fila, columna)) return null;
        return cuadricula[fila][columna];
    }

    public void setPieza(int fila, int columna, Pieza pieza) {
        if (dentroDelTablero(fila, columna)) cuadricula[fila][columna] = pieza;
    }

    public void eliminarPieza(int fila, int columna) {
        if (dentroDelTablero(fila, columna)) cuadricula[fila][columna] = null;
    }

    /**
     * Mueve una pieza de origen a destino.
     * Retorna la pieza capturada, o null si el destino estaba vacío.
     */
    public Pieza moverPieza(int filaOrigen, int colOrigen, int filaDestino, int colDestino) {
        Pieza piezaCapturada                   = cuadricula[filaDestino][colDestino];
        cuadricula[filaDestino][colDestino]    = cuadricula[filaOrigen][colOrigen];
        cuadricula[filaOrigen][colOrigen]      = null;
        return piezaCapturada;
    }

    public boolean dentroDelTablero(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    public boolean estaVacia(int fila, int columna) {
        return dentroDelTablero(fila, columna) && cuadricula[fila][columna] == null;
    }

    public static boolean esLadoRojo(int fila)   { return fila >= 5; }
    public static boolean esLadoNegro(int fila)  { return fila <= 4; }

    public static boolean enPalacioRojo(int fila, int columna) {
        return fila >= 7 && fila <= 9 && columna >= 3 && columna <= 5;
    }

    public static boolean enPalacioNegro(int fila, int columna) {
        return fila >= 0 && fila <= 2 && columna >= 3 && columna <= 5;
    }

    /**
     * Cuenta las piezas entre dos casillas en línea recta.
     * Usado por Carro, Cañón y la regla de generales enfrentados.
     */
    public int contarPiezasEntreMedias(int fila1, int col1, int fila2, int col2) {
        int cantidad = 0;
        if (fila1 == fila2) {
            int colMin = Math.min(col1, col2) + 1;
            int colMax = Math.max(col1, col2);
            for (int c = colMin; c < colMax; c++) {
                if (cuadricula[fila1][c] != null) cantidad++;
            }
        } else if (col1 == col2) {
            int filaMin = Math.min(fila1, fila2) + 1;
            int filaMax = Math.max(fila1, fila2);
            for (int f = filaMin; f < filaMax; f++) {
                if (cuadricula[f][col1] != null) cantidad++;
            }
        }
        return cantidad;
    }
}
