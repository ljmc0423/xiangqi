/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * Carro de Guerra (車/俥) — como la torre: horizontal/vertical sin límite, no salta piezas.
 *
 * REQUISITO: clase final.
 */
/**
 *
 * @author ljmc2
 */
public final class Carro extends Pieza {

    public Carro(Color color) {
        super(color, "Carro", color == Color.ROJO ? "俥" : "車");
    }

    @Override
    public final boolean esMovimientoValido(int filaOrigen, int colOrigen,
                                     int filaDestino, int colDestino, Tablero tablero) {
        try {
            // Debe moverse en línea recta (misma fila O misma columna)
            boolean mismaFila    = filaOrigen == filaDestino;
            boolean mismaColumna = colOrigen  == colDestino;
            if (!mismaFila && !mismaColumna) return false;

            // Debe moverse al menos 1 casilla
            if (mismaFila && mismaColumna) return false;

            // El camino debe estar completamente despejado
            int piezasEnCamino = tablero.contarPiezasEntreMedias(filaOrigen, colOrigen, filaDestino, colDestino);
            if (piezasEnCamino > 0) return false;

            return esVaciaOEnemiga(filaDestino, colDestino, tablero);
        } catch (Exception e) {
            return false;
        }
    }
}
